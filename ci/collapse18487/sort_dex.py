import struct, sys, zlib, hashlib, pathlib
# ترتيب class_defs حسب type_idx (مواصفة dex) + إصلاح checksum/signature
# d8 أخرجها غير مرتبة في 18487 فرفضها ART: Out-of-order entry types
for path in sys.argv[1:]:
    data = bytearray(pathlib.Path(path).read_bytes())
    assert data[:4] == b"dex\n", path
    cd_size, cd_off = struct.unpack_from("<II", data, 0x60)
    entries = [bytes(data[cd_off+32*i:cd_off+32*(i+1)]) for i in range(cd_size)]
    tids = [struct.unpack_from("<I", e, 0)[0] for e in entries]
    if tids != sorted(tids):
        entries.sort(key=lambda e: struct.unpack_from("<I", e, 0)[0])
        for i, e in enumerate(entries):
            data[cd_off+32*i:cd_off+32*(i+1)] = e
        # signature: sha1 of everything except magic(8)+checksum(4)+signature(20)
        data[12:32] = hashlib.sha1(data[32:]).digest()
        # checksum: adler32 of everything except magic+checksum
        struct.pack_into("<I", data, 8, zlib.adler32(data[12:]) & 0xffffffff)
        pathlib.Path(path).write_bytes(data)
        print(f"sort_dex {path}: class_defs {cd_size} sorted + header fixed")
    else:
        print(f"sort_dex {path}: class_defs {cd_size} already sorted")
