import struct, sys, pathlib
# حارس ترتيب dex: الأب/الواجهات قبل الابن في class_defs، ولا annotation مكررة النوع
# (18487: MemberClasses مكررة رفضها ART بـ Out-of-order entry types)
for path in sys.argv[1:]:
    data = pathlib.Path(path).read_bytes()
    assert data[:4] == b"dex\n", path
    cd_size, cd_off = struct.unpack_from("<II", data, 0x60)
    pos = {}
    defs = []
    for i in range(cd_size):
        tid, flags, super_tid, ioff = struct.unpack_from("<IIII", data, cd_off + 32 * i)
        pos[tid] = i
        defs.append((tid, super_tid, ioff))
    viol = 0
    for i, (tid, super_tid, ioff) in enumerate(defs):
        if super_tid in pos and pos[super_tid] > i:
            viol += 1
        if ioff:
            n = struct.unpack_from("<I", data, ioff)[0]
            for j in range(n):
                it = struct.unpack_from("<H", data, ioff + 4 + 2 * j)[0]
                if it in pos and pos[it] > i:
                    viol += 1
    print(f"guard_dex_order {path}: class_defs={cd_size} topo_violations={viol}")
    if viol:
        sys.exit(1)
