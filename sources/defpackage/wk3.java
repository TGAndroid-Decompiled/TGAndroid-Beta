package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class wk3 extends ChatActivityEnterView {
    public final om3 V7;

    public wk3(om3 om3Var, Activity activity, hm3 hm3Var) {
        super(activity, hm3Var, null, false, null);
        this.V7 = om3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            om3 om3Var = this.V7;
            Activity parentActivity = om3Var.getParentActivity();
            i = ((e) om3Var).classGuid;
            bm.Y2(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void e1(float f) {
        om3 om3Var = this.V7;
        om3Var.A1.setInputBubbleHeight(f);
        om3Var.O2();
        om3Var.P2();
    }

    @Override
    public final int getMessagesCount() {
        CharSequence fieldText;
        om3 om3Var = this.V7;
        int i = om3Var.U0;
        wk3 wk3Var = om3Var.D1;
        if (wk3Var == null) {
            fieldText = "";
        } else {
            fieldText = wk3Var.getFieldText();
        }
        return Math.max(1, i + (!TextUtils.isEmpty(fieldText) ? 1 : 0));
    }

    @Override
    public final long getStarsPrice() {
        om3 om3Var = this.V7;
        ArrayList arrayList = om3Var.K2;
        if (arrayList == null) {
            return 0L;
        }
        int size = arrayList.size();
        int i = 0;
        long j = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long longValue = ((Long) obj).longValue();
            long M1 = om3Var.getMessagesController().M1(longValue);
            if (M1 <= 0 && longValue > 0) {
                M1 = si3.j(om3Var.getMessagesController().P2(longValue));
            }
            j += M1;
        }
        return j;
    }
}
