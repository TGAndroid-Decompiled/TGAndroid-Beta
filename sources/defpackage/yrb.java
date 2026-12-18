package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class yrb extends pqb {
    public final vk9 M;
    public final xrb N;
    public final qj9 O;
    public final ImageReceiver P;
    public final hn Q;
    public final jo R;
    public boolean S;

    public yrb(Context context, rqb rqbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction, q14 q14Var) {
        super(context, rqbVar, tL_mediaAreaSuggestedReaction);
        TLRPC.TL_availableReaction tL_availableReaction;
        ArrayList arrayList;
        xrb xrbVar = new xrb(this);
        this.N = xrbVar;
        qj9 qj9Var = new qj9(this);
        this.O = qj9Var;
        this.P = new ImageReceiver(this);
        this.Q = new hn(this);
        this.R = new jo(false, false, false);
        vk9 d = vk9.d(tL_mediaAreaSuggestedReaction.reaction);
        this.M = d;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            xrbVar.b(true, false);
        }
        xrbVar.c(getScaleX());
        qj9Var.e(d);
        q14Var.getClass();
        String str = d.f;
        str = str == null ? ug7.U(rm.e(q14Var.b, d.g)) : str;
        if (str != null && (arrayList = (ArrayList) q14Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                q14Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.M.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(ztc.w0).r.get(this.M.f)) != null) {
            this.P.c0(qy5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
        }
        jo joVar = this.R;
        joVar.b = 17;
        joVar.x(cm.q1("fonts/rcondensedbold.ttf"));
        this.R.w(cm.M(18.0f));
        this.R.N = cm.q.x;
        if (tL_mediaAreaSuggestedReaction.dark) {
            this.N.a();
            this.R.u(-1);
        }
    }

    @Override
    public final void a(Canvas canvas) {
        float f;
        int i;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        xrb xrbVar = this.N;
        xrbVar.setBounds(0, 0, measuredWidth, measuredHeight);
        xrbVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = xrbVar.getBounds().centerX() - measuredWidth2;
        float centerY = xrbVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = xrbVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = xrbVar.getBounds().centerY() + measuredWidth2;
        float height = (xrbVar.getBounds().height() * 0.427f) + xrbVar.getBounds().top;
        float f2 = height - measuredWidth2;
        float f3 = height + measuredWidth2;
        if (this.S) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.Q.e(false, f);
        Rect rect = cm.Q;
        rect.set((int) centerX, (int) cm.U1(centerY, f2, e), (int) centerX2, (int) cm.U1(centerY2, f3, e));
        if (xrbVar.a == 1) {
            i = -1;
        } else {
            i = -16777216;
        }
        qj9 qj9Var = this.O;
        qj9Var.d(i);
        qj9Var.c(rect);
        qj9Var.a(canvas);
        float height2 = (xrbVar.getBounds().height() * 0.839f) + xrbVar.getBounds().top;
        jo joVar = this.R;
        joVar.setBounds(xrbVar.getBounds().left, (int) (height2 - cm.M(10.0f)), xrbVar.getBounds().right, (int) (cm.M(10.0f) + height2));
        canvas.save();
        canvas.scale(e, e, xrbVar.getBounds().centerX(), height2);
        joVar.draw(canvas);
        canvas.restore();
    }

    public final void c(TL_stories.StoryViews storyViews, boolean z) {
        boolean z2;
        boolean z3;
        float f = 0.0f;
        hn hnVar = this.Q;
        if (storyViews != null) {
            for (int i = 0; i < storyViews.reactions.size(); i++) {
                if (yk9.c(storyViews.reactions.get(i).reaction, this.M)) {
                    if (z && this.S) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (storyViews.reactions.get(i).count > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.S = z3;
                    this.R.t(cm.p0(storyViews.reactions.get(i).count, 0), z2, true);
                    if (!z) {
                        if (this.S) {
                            f = 1.0f;
                        }
                        hnVar.e(true, f);
                        return;
                    }
                    return;
                }
            }
        }
        this.S = false;
        invalidate();
        if (!z) {
            if (this.S) {
                f = 1.0f;
            }
            hnVar.e(true, f);
        }
    }

    public rm getAnimatedEmojiDrawable() {
        return this.O.b;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O.b(true);
        this.P.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O.b(false);
        this.P.J();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.R.w(Math.min(cm.M(18.0f), getMeasuredHeight() * 0.156f));
    }

    @Override
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            this.N.c(f);
            super.setScaleX(f);
        }
    }
}
