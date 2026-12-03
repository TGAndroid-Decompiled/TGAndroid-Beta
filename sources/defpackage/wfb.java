package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class wfb extends neb {
    public final ga9 J;
    public final vfb K;
    public final z89 L;
    public final ImageReceiver M;
    public final um N;
    public final un O;
    public boolean P;

    public wfb(Context context, peb pebVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction, xx3 xx3Var) {
        super(context, pebVar, tL_mediaAreaSuggestedReaction);
        TLRPC.TL_availableReaction tL_availableReaction;
        ArrayList arrayList;
        vfb vfbVar = new vfb(this);
        this.K = vfbVar;
        z89 z89Var = new z89(this);
        this.L = z89Var;
        this.M = new ImageReceiver(this);
        this.N = new um(this);
        this.O = new un(false, false, false);
        ga9 d = ga9.d(tL_mediaAreaSuggestedReaction.reaction);
        this.J = d;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            vfbVar.b(true, false);
        }
        vfbVar.c(getScaleX());
        z89Var.e(d);
        xx3Var.getClass();
        String str = d.f;
        str = str == null ? u87.U(em.e(xx3Var.b, d.g)) : str;
        if (str != null && (arrayList = (ArrayList) xx3Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                xx3Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.J.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) iw6.d0(ygc.t0).r.get(this.J.f)) != null) {
            this.M.d0(er5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
        }
        un unVar = this.O;
        unVar.b = 17;
        unVar.x(pl.p1("fonts/rcondensedbold.ttf"));
        this.O.w(pl.M(18.0f));
        this.O.N = pl.q.x;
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
        vfb vfbVar = this.K;
        vfbVar.setBounds(0, 0, measuredWidth, measuredHeight);
        vfbVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = vfbVar.getBounds().centerX() - measuredWidth2;
        float centerY = vfbVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = vfbVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = vfbVar.getBounds().centerY() + measuredWidth2;
        float height = (vfbVar.getBounds().height() * 0.427f) + vfbVar.getBounds().top;
        float f2 = height - measuredWidth2;
        float f3 = height + measuredWidth2;
        if (this.P) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.N.e(false, f);
        Rect rect = pl.Q;
        rect.set((int) centerX, (int) pl.T1(centerY, f2, e), (int) centerX2, (int) pl.T1(centerY2, f3, e));
        if (vfbVar.a == 1) {
            i = -1;
        } else {
            i = -16777216;
        }
        z89 z89Var = this.L;
        z89Var.d(i);
        z89Var.c(rect);
        z89Var.a(canvas);
        float height2 = (vfbVar.getBounds().height() * 0.839f) + vfbVar.getBounds().top;
        un unVar = this.O;
        unVar.setBounds(vfbVar.getBounds().left, (int) (height2 - pl.M(10.0f)), vfbVar.getBounds().right, (int) (pl.M(10.0f) + height2));
        canvas.save();
        canvas.scale(e, e, vfbVar.getBounds().centerX(), height2);
        unVar.draw(canvas);
        canvas.restore();
    }

    public final void c(TL_stories.StoryViews storyViews, boolean z) {
        boolean z2;
        boolean z3;
        float f = 0.0f;
        um umVar = this.N;
        if (storyViews != null) {
            for (int i = 0; i < storyViews.reactions.size(); i++) {
                if (ja9.c(storyViews.reactions.get(i).reaction, this.J)) {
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
                    this.O.t(pl.p0(storyViews.reactions.get(i).count, 0), z2, true);
                    if (!z) {
                        if (this.P) {
                            f = 1.0f;
                        }
                        umVar.e(true, f);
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
            umVar.e(true, f);
        }
    }

    public em getAnimatedEmojiDrawable() {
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
        this.O.w(Math.min(pl.M(18.0f), getMeasuredHeight() * 0.156f));
    }

    @Override
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            this.K.c(f);
            super.setScaleX(f);
        }
    }
}
