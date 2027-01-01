package dev.togo.rider.source18419;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/**
 * 18453: نقل FlowRow كاملة من smali إلى سورس Java مترجم
 * (jadx exit 0 متقاطعًا مع smali tree152) بنقل حرفي: نفس
 * الفجوة 4dp واتجاه RTL والقياس والتخطيط وflush بترتيب
 * باراميتراته الأصلي (y/rowH/rowW refs).
 */
public class FlowRowSource extends ViewGroup {
    private final int gap;

    public FlowRowSource(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.gap = (int) (4 * getResources().getDisplayMetrics().density);
        setLayoutDirection(1);
    }

    @Override protected void onMeasure(int widthMeasureSpec,
            int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int avail = size > 0
                ? (size - getPaddingLeft()) - getPaddingRight() : 0;
        int height = getPaddingTop() + getPaddingBottom();
        int childCount = getChildCount();
        int rowH = 0;
        int rowW = 0;
        for (int i = 0; i < childCount; i++) {
            View child = getChildAt(i);
            if (child.getVisibility() != 8) {
                child.measure(View.MeasureSpec.makeMeasureSpec(0, 0),
                        View.MeasureSpec.makeMeasureSpec(0, 0));
                int measuredWidth = child.getMeasuredWidth();
                int measuredHeight = child.getMeasuredHeight();
                int next = rowW == 0 ? measuredWidth
                        : this.gap + rowW + measuredWidth;
                if (avail > 0 && rowW > 0 && next > avail) {
                    height += rowH + this.gap;
                    rowH = measuredHeight;
                    rowW = measuredWidth;
                } else {
                    rowH = Math.max(rowH, measuredHeight);
                    rowW = next;
                }
            }
        }
        int totalH = height + rowH;
        if (size <= 0) {
            size = getPaddingRight() + rowW + getPaddingLeft();
        }
        setMeasuredDimension(size, totalH);
    }

    @Override protected void onLayout(boolean changed, int l, int t, int r,
            int b) {
        boolean rtl = getLayoutDirection() == 1;
        int avail = ((r - l) - getPaddingLeft()) - getPaddingRight();
        Ref.IntRef y = new Ref.IntRef();
        y.element = getPaddingTop();
        Ref.IntRef rowW = new Ref.IntRef();
        Ref.IntRef rowH = new Ref.IntRef();
        ArrayList row = new ArrayList();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View child = getChildAt(i);
            if (child.getVisibility() != 8) {
                int measuredWidth = child.getMeasuredWidth();
                int next = row.isEmpty() ? measuredWidth
                        : rowW.element + this.gap + measuredWidth;
                if (avail > 0 && !row.isEmpty() && next > avail) {
                    onLayout$flush(row, rtl, this, avail, y, rowH, rowW);
                }
                row.add(TuplesKt.to(child, Integer.valueOf(i)));
                if (row.size() != 1) {
                    measuredWidth = rowW.element + this.gap + measuredWidth;
                }
                rowW.element = measuredWidth;
                rowH.element = Math.max(rowH.element,
                        child.getMeasuredHeight());
            }
        }
        onLayout$flush(row, rtl, this, avail, y, rowH, rowW);
    }

    private static final void onLayout$flush(ArrayList row, boolean rtl,
            FlowRowSource self, int avail, Ref.IntRef y, Ref.IntRef rowH,
            Ref.IntRef rowW) {
        if (row.isEmpty()) {
            return;
        }
        if (rtl) {
            int right = self.getPaddingLeft() + avail;
            Iterator it = row.iterator();
            while (it.hasNext()) {
                View child = (View) ((Pair) it.next()).component1();
                int left = right - child.getMeasuredWidth();
                int clampedLeft = left < self.getPaddingLeft()
                        ? self.getPaddingLeft() : left;
                child.layout(clampedLeft, y.element,
                        child.getMeasuredWidth() + left
                                > self.getPaddingLeft() + avail
                                ? self.getPaddingLeft() + avail
                                : left + child.getMeasuredWidth(),
                        y.element + child.getMeasuredHeight());
                right = clampedLeft - self.gap;
            }
        } else {
            int left = self.getPaddingLeft();
            Iterator it = row.iterator();
            while (it.hasNext()) {
                View child = (View) ((Pair) it.next()).component1();
                child.layout(left, y.element,
                        child.getMeasuredWidth() + left,
                        y.element + child.getMeasuredHeight());
                left += child.getMeasuredWidth() + self.gap;
            }
        }
        y.element += rowH.element + self.gap;
        row.clear();
        rowW.element = 0;
        rowH.element = 0;
    }
}
