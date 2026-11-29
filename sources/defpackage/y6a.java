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
public final class y6a extends FrameLayout {
    public long E;
    public final t6a F;
    public final ArrayList G;
    public final ArrayList H;
    public final f6a I;
    public float J;
    public final v6a a;
    public float b;
    public float c;
    public float d;
    public final w6a e;
    public float f;
    public final s6a h;
    public float n;
    public final lfb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public y6a(lfb lfbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new f6a();
        f73 f73Var = lfbVar.E;
        this.r = lfbVar;
        s6a s6aVar = new s6a(this, lfbVar, getContext());
        this.h = s6aVar;
        Drawable e = b10.e(context, 2131232745);
        this.s = e;
        asb.x(this, e, brb.h5, f73Var, PorterDuff.Mode.MULTIPLY);
        w6a w6aVar = new w6a(this, context);
        this.e = w6aVar;
        t6a t6aVar = new t6a(this, context);
        this.F = t6aVar;
        t6aVar.b(new lw(this, (byte) 4));
        v6a v6aVar = new v6a(this, lfbVar, context);
        this.a = v6aVar;
        t6aVar.setAdapter(v6aVar);
        w6aVar.addView(t6aVar, dve.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(s6aVar, dve.c(-1.0f, -1));
        addView(w6aVar);
        setVisibility(4);
    }

    public float getCurrentTopOffset() {
        float f = this.d;
        r6a currentPage = getCurrentPage();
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
        ArrayList E = ye7.t1(this.r.h).e0.E(aec.h(aec.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ?? obj2 = new Object();
                obj2.b = (y8b) E.get(i3);
                arrayList2.add(obj2);
            }
        }
        s6a s6aVar = this.h;
        ArrayList arrayList3 = s6aVar.H;
        ArrayList arrayList4 = s6aVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        s6aVar.d();
        if (s6aVar.getMeasuredHeight() > 0) {
            s6aVar.c(i, false, false);
        } else {
            s6aVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((y5a) arrayList3.get(i4)).a(((y5a) arrayList3.get(i4)).b);
        }
        t6a t6aVar = this.F;
        t6aVar.setAdapter(null);
        v6a v6aVar = this.a;
        t6aVar.setAdapter(v6aVar);
        v6aVar.g();
        t6aVar.setCurrentItem(i);
    }

    public y5a getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public r6a getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                if (((Integer) ((r6a) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                    return (r6a) arrayList.get(i);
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
                return ((x6a) arrayList.get(closestPosition)).a;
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
            i3 = hm.m;
        } else {
            i3 = 0;
        }
        int size = View.MeasureSpec.getSize(i2);
        s6a s6aVar = this.h;
        ((FrameLayout.LayoutParams) s6aVar.getLayoutParams()).topMargin = i3;
        this.n = s6aVar.getFinalHeight();
        this.b = hm.L(20.0f) + i3;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = hm.m;
        float L = (((hm.L(20.0f) + i3) + this.n) + hm.L(24.0f)) - hm.m;
        this.d = L;
        this.c = size - L;
        while (true) {
            ArrayList arrayList = this.H;
            if (i4 < arrayList.size()) {
                ((r6a) arrayList.get(i4)).setListBottomPadding(this.d);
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
        r6a currentPage;
        float f;
        if (this.y >= hm.L(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (i >= hm.L(20.0f)) {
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
            ofFloat.addUpdateListener(new o69(this, (byte) 24));
            ofFloat.setInterpolator(hb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i > 0 && (currentPage = getCurrentPage()) != null) {
            currentPage.r.dispatchTouchEvent(hm.R());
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
            lfb lfbVar = this.r;
            x88 w = lfbVar.w();
            ifb ifbVar = lfbVar.t0;
            int i3 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            s6a s6aVar = this.h;
            if (i3 == 0 && this.f != 1.0f) {
                if (lfbVar.O0 != null) {
                    s67 s67Var = (s67) lfbVar.O0.i.get(Utilities.j(s6aVar.getClosestPosition(), lfbVar.O0.i.size() - 1, 0));
                    long b = s8b.b(s67Var);
                    ImageReceiver imageReceiver = ifbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        ifbVar.c = null;
                    }
                    bfb bfbVar = lfbVar.o0;
                    int i4 = s67Var.l.id;
                    lfb lfbVar2 = bfbVar.O0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= bfbVar.y0.size()) {
                            break;
                        } else if (b == s8b.b(lfbVar2.O0.f(((Integer) ((ArrayList) bfbVar.y0.get(i5)).get(0)).intValue()))) {
                            if (lfbVar2.R0) {
                                i2 = (bfbVar.y0.size() - 1) - i5;
                            } else {
                                i2 = i5;
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < ((ArrayList) bfbVar.y0.get(i5)).size()) {
                                    if (((Integer) ((ArrayList) bfbVar.y0.get(i5)).get(i6)).intValue() == i4) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (bfbVar.getCurrentPeerView() != null && bfbVar.getCurrentItem() == i2) {
                                x88 currentPeerView = bfbVar.getCurrentPeerView();
                                if (currentPeerView.z1 != i6) {
                                    currentPeerView.z1 = i6;
                                    currentPeerView.c1(false);
                                }
                            } else {
                                bfbVar.x(i2, false);
                                x88 currentPeerView2 = bfbVar.getCurrentPeerView();
                                if (currentPeerView2 != null) {
                                    t9b t9bVar = (t9b) currentPeerView2.getParent();
                                    t9bVar.a(true);
                                    ArrayList arrayList = bfbVar.y0;
                                    x88 x88Var = t9bVar.a;
                                    long j = t9bVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = t9bVar.c;
                                        x88Var.r1 = j;
                                        x88Var.p1 = arrayList2;
                                        x88Var.e0(i6);
                                    } else {
                                        x88Var.P0(i6, j);
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                } else if (w != null && w.z1 != (closestPosition = s6aVar.getClosestPosition())) {
                    w.z1 = closestPosition;
                    w.c1(false);
                }
                s6aVar.d.abortAnimation();
                ValueAnimator valueAnimator = s6aVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    s6aVar.N = null;
                }
                s6aVar.c(s6aVar.L, false, true);
            }
            if (w != null) {
                c88 c88Var = w.S0;
                s6aVar.a = c88Var.getTop();
                s6aVar.b = c88Var.getMeasuredWidth();
                s6aVar.c = c88Var.getMeasuredHeight();
            }
            s6aVar.setProgressToOpen(this.f);
            t6a t6aVar = this.F;
            if (t6aVar.x0 && this.f != 1.0f) {
                t6aVar.onTouchEvent(hm.R());
            }
            if (this.f == 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            if (this.f != 1.0f) {
                t6aVar.x0 = false;
            }
        }
    }
}
