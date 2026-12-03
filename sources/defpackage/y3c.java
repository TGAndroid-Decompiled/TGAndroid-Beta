package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class y3c extends FrameLayout implements otb {
    public final af0 a;
    public final TextView b;
    public TLRPC.TL_forumTopic c;
    public boolean d;

    public y3c(Context context) {
        super(context);
        af0 af0Var = new af0(context);
        this.a = af0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        ig4.w(textView, wtb.G6, null, 1, 16.0f);
        if (of6.a0) {
            addView(af0Var, sye.d(30, 30.0f, 21, 12.0f, 0.0f, 12.0f, 0.0f));
            addView(textView, sye.d(-1, -2.0f, 21, 12.0f, 0.0f, 56.0f, 0.0f));
            return;
        }
        addView(af0Var, sye.d(30, 30.0f, 16, 12.0f, 0.0f, 12.0f, 0.0f));
        addView(textView, sye.d(-1, -2.0f, 16, 56.0f, 0.0f, 12.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            int M = ol.M(56.0f);
            if (of6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, wtb.j0);
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, wtb.j0);
            }
        }
    }

    public TLRPC.TL_forumTopic getTopic() {
        return this.c;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), 1073741824));
    }

    public void setTopic(TLRPC.TL_forumTopic tL_forumTopic) {
        this.c = tL_forumTopic;
        boolean isEmpty = TextUtils.isEmpty(tL_forumTopic.searchQuery);
        String str = tL_forumTopic.title;
        TextView textView = this.b;
        if (isEmpty) {
            textView.setText(ol.B2(str));
        } else {
            textView.setText(ol.v1(ol.B2(str), tL_forumTopic.searchQuery, null));
        }
        af0 af0Var = this.a;
        jr4.q(af0Var, tL_forumTopic, false, false, null);
        if (af0Var != null && af0Var.getImageReceiver() != null && (af0Var.getImageReceiver().t() instanceof ir4)) {
            ((ir4) af0Var.getImageReceiver().t()).a(wtb.w0(null, wtb.c9, false));
        }
    }

    @Override
    public final void updateColors() {
        af0 af0Var = this.a;
        if (af0Var != null) {
            try {
                if (af0Var.getImageReceiver() != null && (af0Var.getImageReceiver().t() instanceof ir4)) {
                    ((ir4) af0Var.getImageReceiver().t()).a(wtb.w0(null, wtb.c9, false));
                    af0Var.invalidate();
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
