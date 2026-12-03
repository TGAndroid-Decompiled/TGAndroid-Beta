package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class z3c extends FrameLayout implements ptb {
    public final bf0 a;
    public final TextView b;
    public TLRPC.TL_forumTopic c;
    public boolean d;

    public z3c(Context context) {
        super(context);
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        zt2.t(textView, wtb.G6, null, 1, 16.0f);
        if (qf6.a0) {
            addView(bf0Var, sye.d(30, 30.0f, 21, 12.0f, 0.0f, 12.0f, 0.0f));
            addView(textView, sye.d(-1, -2.0f, 21, 12.0f, 0.0f, 56.0f, 0.0f));
            return;
        }
        addView(bf0Var, sye.d(30, 30.0f, 16, 12.0f, 0.0f, 12.0f, 0.0f));
        addView(textView, sye.d(-1, -2.0f, 16, 56.0f, 0.0f, 12.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            int M = pl.M(56.0f);
            if (qf6.a0) {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), 1073741824));
    }

    public void setTopic(TLRPC.TL_forumTopic tL_forumTopic) {
        this.c = tL_forumTopic;
        boolean isEmpty = TextUtils.isEmpty(tL_forumTopic.searchQuery);
        String str = tL_forumTopic.title;
        TextView textView = this.b;
        if (isEmpty) {
            textView.setText(pl.C2(str));
        } else {
            textView.setText(pl.w1(pl.C2(str), tL_forumTopic.searchQuery, null));
        }
        bf0 bf0Var = this.a;
        lr4.q(bf0Var, tL_forumTopic, false, false, null);
        if (bf0Var != null && bf0Var.getImageReceiver() != null && (bf0Var.getImageReceiver().t() instanceof kr4)) {
            ((kr4) bf0Var.getImageReceiver().t()).a(wtb.w0(null, wtb.c9, false));
        }
    }

    @Override
    public final void updateColors() {
        bf0 bf0Var = this.a;
        if (bf0Var != null) {
            try {
                if (bf0Var.getImageReceiver() != null && (bf0Var.getImageReceiver().t() instanceof kr4)) {
                    ((kr4) bf0Var.getImageReceiver().t()).a(wtb.w0(null, wtb.c9, false));
                    bf0Var.invalidate();
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
