package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_stories;
public final class y7a extends FrameLayout {
    public long E;
    public final t7a F;
    public final ArrayList G;
    public final ArrayList H;
    public final f7a I;
    public float J;
    public final v7a a;
    public float b;
    public float c;
    public float d;
    public final w7a e;
    public float f;
    public final s7a h;
    public float n;
    public final jgb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public y7a(jgb jgbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new f7a();
        j63 j63Var = jgbVar.E;
        this.r = jgbVar;
        s7a s7aVar = new s7a(this, jgbVar, getContext());
        this.h = s7aVar;
        Drawable e = b00.e(context, 2131232747);
        this.s = e;
        vsb.x(this, e, xrb.h5, j63Var, PorterDuff.Mode.MULTIPLY);
        w7a w7aVar = new w7a(this, context);
        this.e = w7aVar;
        t7a t7aVar = new t7a(this, context);
        this.F = t7aVar;
        t7aVar.b(new lv(this, (byte) 4));
        v7a v7aVar = new v7a(this, jgbVar, context);
        this.a = v7aVar;
        t7aVar.setAdapter(v7aVar);
        w7aVar.addView(t7aVar, rwe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(s7aVar, rwe.c(-1.0f, -1));
        addView(w7aVar);
        setVisibility(4);
    }

    public float getCurrentTopOffset() {
        float f = this.d;
        r7a currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.getTopOffset();
        }
        return f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.G;
        arrayList2.clear();
        this.E = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ?? obj = new Object();
            obj.a = (TL_stories.StoryItem) arrayList.get(i2);
            arrayList2.add(obj);
        }
        ArrayList E = ef7.s1(this.r.h).e0.E(wec.h(wec.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ?? obj2 = new Object();
                obj2.b = (y9b) E.get(i3);
                arrayList2.add(obj2);
            }
        }
        s7a s7aVar = this.h;
        ArrayList arrayList3 = s7aVar.H;
        ArrayList arrayList4 = s7aVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        s7aVar.d();
        if (s7aVar.getMeasuredHeight() > 0) {
            s7aVar.c(i, false, false);
        } else {
            s7aVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((y6a) arrayList3.get(i4)).a(((y6a) arrayList3.get(i4)).b);
        }
        t7a t7aVar = this.F;
        t7aVar.setAdapter(null);
        v7a v7aVar = this.a;
        t7aVar.setAdapter(v7aVar);
        v7aVar.g();
        t7aVar.setCurrentItem(i);
    }

    public y6a getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public r7a getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                if (((Integer) ((r7a) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                    return (r7a) arrayList.get(i);
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public TL_stories.StoryItem getSelectedStory() {
        int closestPosition = this.h.getClosestPosition();
        if (closestPosition >= 0) {
            ArrayList arrayList = this.G;
            if (closestPosition < arrayList.size()) {
                return ((x7a) arrayList.get(closestPosition)).a;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4 = 0;
        if (this.r.b) {
            i3 = hl.m;
        } else {
            i3 = 0;
        }
        int size = View.MeasureSpec.getSize(i2);
        s7a s7aVar = this.h;
        ((FrameLayout.LayoutParams) s7aVar.getLayoutParams()).topMargin = i3;
        this.n = s7aVar.getFinalHeight();
        this.b = hl.M(20.0f) + i3;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = hl.m;
        float M = (((hl.M(20.0f) + i3) + this.n) + hl.M(24.0f)) - hl.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i4 < arrayList.size()) {
                ((r7a) arrayList.get(i4)).setListBottomPadding(this.d);
                i4++;
            } else {
                super.onMeasure(i, i2);
                return;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        boolean z;
        boolean z2;
        r7a currentPage;
        float f;
        if (this.y >= hl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (i >= hl.M(20.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 != z) {
            float f2 = this.J;
            if (z2) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            ofFloat.addUpdateListener(new q79(this, (byte) 22));
            ofFloat.setInterpolator(hb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i > 0 && (currentPage = getCurrentPage()) != null) {
            currentPage.r.dispatchTouchEvent(hl.S());
            FrameLayout frameLayout = currentPage.c;
            if (frameLayout.getTranslationY() != 0.0f) {
                currentPage.d.A((int) frameLayout.getTranslationY(), 250L, hb.w);
            }
        }
    }

    public void setOffset(float f) {
        int i;
        int closestPosition;
        int i2;
        if (this.w != f) {
            this.w = f;
            this.e.setTranslationY(((-this.d) + getMeasuredHeight()) - this.w);
            float f2 = this.f;
            this.f = Utilities.i(f / this.c, 1.0f, 0.0f);
            jgb jgbVar = this.r;
            t98 w = jgbVar.w();
            ggb ggbVar = jgbVar.t0;
            int i3 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            s7a s7aVar = this.h;
            if (i3 == 0 && this.f != 1.0f) {
                if (jgbVar.O0 != null) {
                    a77 a77Var = (a77) jgbVar.O0.i.get(Utilities.j(s7aVar.getClosestPosition(), jgbVar.O0.i.size() - 1, 0));
                    long b = s9b.b(a77Var);
                    ImageReceiver imageReceiver = ggbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        ggbVar.c = null;
                    }
                    zfb zfbVar = jgbVar.o0;
                    int i4 = a77Var.l.id;
                    jgb jgbVar2 = zfbVar.O0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= zfbVar.y0.size()) {
                            break;
                        } else if (b == s9b.b(jgbVar2.O0.f(((Integer) ((ArrayList) zfbVar.y0.get(i5)).get(0)).intValue()))) {
                            if (jgbVar2.R0) {
                                i2 = (zfbVar.y0.size() - 1) - i5;
                            } else {
                                i2 = i5;
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < ((ArrayList) zfbVar.y0.get(i5)).size()) {
                                    if (((Integer) ((ArrayList) zfbVar.y0.get(i5)).get(i6)).intValue() == i4) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (zfbVar.getCurrentPeerView() != null && zfbVar.getCurrentItem() == i2) {
                                t98 currentPeerView = zfbVar.getCurrentPeerView();
                                if (currentPeerView.z1 != i6) {
                                    currentPeerView.z1 = i6;
                                    currentPeerView.c1(false);
                                }
                            } else {
                                zfbVar.x(i2, false);
                                t98 currentPeerView2 = zfbVar.getCurrentPeerView();
                                if (currentPeerView2 != null) {
                                    sab sabVar = (sab) currentPeerView2.getParent();
                                    sabVar.a(true);
                                    ArrayList arrayList = zfbVar.y0;
                                    t98 t98Var = sabVar.a;
                                    long j = sabVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = sabVar.c;
                                        t98Var.r1 = j;
                                        t98Var.p1 = arrayList2;
                                        t98Var.e0(i6);
                                    } else {
                                        t98Var.P0(i6, j);
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                } else if (w != null && w.z1 != (closestPosition = s7aVar.getClosestPosition())) {
                    w.z1 = closestPosition;
                    w.c1(false);
                }
                s7aVar.d.abortAnimation();
                ValueAnimator valueAnimator = s7aVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    s7aVar.N = null;
                }
                s7aVar.c(s7aVar.L, false, true);
            }
            if (w != null) {
                z88 z88Var = w.S0;
                s7aVar.a = z88Var.getTop();
                s7aVar.b = z88Var.getMeasuredWidth();
                s7aVar.c = z88Var.getMeasuredHeight();
            }
            s7aVar.setProgressToOpen(this.f);
            t7a t7aVar = this.F;
            if (t7aVar.x0 && this.f != 1.0f) {
                t7aVar.onTouchEvent(hl.S());
            }
            if (this.f == 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            if (this.f != 1.0f) {
                t7aVar.x0 = false;
            }
        }
    }
}
