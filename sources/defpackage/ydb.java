package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ydb extends qcb {
    public final k89 J;
    public final xdb K;
    public final d79 L;
    public final ImageReceiver M;
    public final mm N;
    public final hn O;
    public boolean P;

    public ydb(Context context, scb scbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction, fw3 fw3Var) {
        super(context, scbVar, tL_mediaAreaSuggestedReaction);
        TLRPC.TL_availableReaction tL_availableReaction;
        ArrayList arrayList;
        xdb xdbVar = new xdb(this);
        this.K = xdbVar;
        d79 d79Var = new d79(this);
        this.L = d79Var;
        this.M = new ImageReceiver(this);
        this.N = new mm(this);
        this.O = new hn(false, false, false);
        k89 d = k89.d(tL_mediaAreaSuggestedReaction.reaction);
        this.J = d;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            xdbVar.b(true, false);
        }
        xdbVar.c(getScaleX());
        d79Var.e(d);
        fw3Var.getClass();
        String str = d.f;
        str = str == null ? a77.U(wl.e(fw3Var.b, d.g)) : str;
        if (str != null && (arrayList = (ArrayList) fw3Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                fw3Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.J.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) qu6.d0(wec.t0).r.get(this.J.f)) != null) {
            this.M.d0(mp5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
        }
        hn hnVar = this.O;
        hnVar.b = 17;
        hnVar.x(hl.o1("fonts/rcondensedbold.ttf"));
        this.O.w(hl.M(18.0f));
        this.O.N = hl.q.x;
        if (tL_mediaAreaSuggestedReaction.dark) {
            this.K.a();
            this.O.u(-1);
        }
    }

    @Override
    public final void a(Canvas canvas) {
        float f;
        int i;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        xdb xdbVar = this.K;
        xdbVar.setBounds(0, 0, measuredWidth, measuredHeight);
        xdbVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = xdbVar.getBounds().centerX() - measuredWidth2;
        float centerY = xdbVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = xdbVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = xdbVar.getBounds().centerY() + measuredWidth2;
        float height = (xdbVar.getBounds().height() * 0.427f) + xdbVar.getBounds().top;
        float f2 = height - measuredWidth2;
        float f3 = height + measuredWidth2;
        if (this.P) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.N.e(false, f);
        Rect rect = hl.Q;
        rect.set((int) centerX, (int) hl.S1(centerY, f2, e), (int) centerX2, (int) hl.S1(centerY2, f3, e));
        if (xdbVar.a == 1) {
            i = -1;
        } else {
            i = -16777216;
        }
        d79 d79Var = this.L;
        d79Var.d(i);
        d79Var.c(rect);
        d79Var.a(canvas);
        float height2 = (xdbVar.getBounds().height() * 0.839f) + xdbVar.getBounds().top;
        hn hnVar = this.O;
        hnVar.setBounds(xdbVar.getBounds().left, (int) (height2 - hl.M(10.0f)), xdbVar.getBounds().right, (int) (hl.M(10.0f) + height2));
        canvas.save();
        canvas.scale(e, e, xdbVar.getBounds().centerX(), height2);
        hnVar.draw(canvas);
        canvas.restore();
    }

    public final void c(TL_stories.StoryViews storyViews, boolean z) {
        boolean z2;
        boolean z3;
        float f = 0.0f;
        mm mmVar = this.N;
        if (storyViews != null) {
            for (int i = 0; i < storyViews.reactions.size(); i++) {
                if (n89.c(storyViews.reactions.get(i).reaction, this.J)) {
                    if (z && this.P) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (storyViews.reactions.get(i).count > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.P = z3;
                    this.O.t(hl.p0(storyViews.reactions.get(i).count, 0), z2, true);
                    if (!z) {
                        if (this.P) {
                            f = 1.0f;
                        }
                        mmVar.e(true, f);
                        return;
                    }
                    return;
                }
            }
        }
        this.P = false;
        invalidate();
        if (!z) {
            if (this.P) {
                f = 1.0f;
            }
            mmVar.e(true, f);
        }
    }

    public wl getAnimatedEmojiDrawable() {
        return this.L.b;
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
        this.L.b(true);
        this.M.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.b(false);
        this.M.K();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.O.w(Math.min(hl.M(18.0f), getMeasuredHeight() * 0.156f));
    }

    @Override
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            this.K.c(f);
            super.setScaleX(f);
        }
    }
}
