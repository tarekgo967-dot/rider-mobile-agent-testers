package dev.togo.rider.source18419;

import android.text.Layout;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;
import dev.togo.rider.offlinemap.MapSheet;

/** 18470: نقل MapSheet$NoteMovement حرفيًا (18391: ضغطة
 * طويلة >=500ms على تليفون تنسخه وتستهلك الحدث، والضغطة
 * العادية تمر للاتصال عبر super). downSpan نوعه الغلاف
 * MapSheet$PhoneSpan كما الأصل (cast في spanAt للغلاف). */
public class MapSheetNoteMovementSource extends LinkMovementMethod {
    private long downTime;
    private MapSheet.PhoneSpan downSpan;

    protected MapSheetNoteMovementSource() {
    }

    private MapSheet.PhoneSpan spanAt(TextView textView,
            Spannable spannable, MotionEvent motionEvent) {
        Layout layout = textView.getLayout();
        if (layout == null) {
            return null;
        }
        int x = ((int) motionEvent.getX())
                - textView.getTotalPaddingLeft()
                + textView.getScrollX();
        int y = ((int) motionEvent.getY())
                - textView.getTotalPaddingTop()
                + textView.getScrollY();
        int offset = layout.getOffsetForHorizontal(
                layout.getLineForVertical(y), x);
        Object[] spans = spannable.getSpans(offset, offset,
                MapSheet.PhoneSpan.class);
        if (spans.length <= 0) {
            return null;
        }
        return (MapSheet.PhoneSpan) spans[0];
    }

    @Override
    public boolean onTouchEvent(TextView textView,
            Spannable spannable, MotionEvent motionEvent) {
        int action = motionEvent.getActionMasked();
        if (action == 0) {
            this.downTime = motionEvent.getEventTime();
            this.downSpan = spanAt(textView, spannable, motionEvent);
        } else if (action == 1 && this.downSpan != null
                && this.downSpan.isPhone
                && motionEvent.getEventTime() - this.downTime >= 500) {
            this.downSpan.copyNumber();
            this.downSpan = null;
            return true;
        }
        return super.onTouchEvent(textView, spannable, motionEvent);
    }
}
