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
public final class y8a extends FrameLayout {
    public long E;
    public final t8a F;
    public final ArrayList G;
    public final ArrayList H;
    public final f8a I;
    public float J;
    public final v8a a;
    public float b;
    public float c;
    public float d;
    public final w8a e;
    public float f;
    public final s8a h;
    public float n;
    public final khb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public y8a(khb khbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new f8a();
        d73 d73Var = khbVar.E;
        this.r = khbVar;
        s8a s8aVar = new s8a(this, khbVar, getContext());
        this.h = s8aVar;
        Drawable e = m00.e(context, 2131232747);
        this.s = e;
        xtb.x(this, e, zsb.h5, d73Var, PorterDuff.Mode.MULTIPLY);
        w8a w8aVar = new w8a(this, context);
        this.e = w8aVar;
        t8a t8aVar = new t8a(this, context);
        this.F = t8aVar;
        t8aVar.b(new kv(this, (byte) 4));
        v8a v8aVar = new v8a(this, khbVar, context);
        this.a = v8aVar;
        t8aVar.setAdapter(v8aVar);
        w8aVar.addView(t8aVar, rxe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(s8aVar, rxe.c(-1.0f, -1));
        addView(w8aVar);
        setVisibility(4);
    }

    public float getCurrentTopOffset() {
        float f = this.d;
        r8a currentPage = getCurrentPage();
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
        ArrayList E = fg7.s1(this.r.h).e0.E(yfc.h(yfc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ?? obj2 = new Object();
                obj2.b = (zab) E.get(i3);
                arrayList2.add(obj2);
            }
        }
        s8a s8aVar = this.h;
        ArrayList arrayList3 = s8aVar.H;
        ArrayList arrayList4 = s8aVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        s8aVar.d();
        if (s8aVar.getMeasuredHeight() > 0) {
            s8aVar.c(i, false, false);
        } else {
            s8aVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((y7a) arrayList3.get(i4)).a(((y7a) arrayList3.get(i4)).b);
        }
        t8a t8aVar = this.F;
        t8aVar.setAdapter(null);
        v8a v8aVar = this.a;
        t8aVar.setAdapter(v8aVar);
        v8aVar.g();
        t8aVar.setCurrentItem(i);
    }

    public y7a getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public r8a getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                if (((Integer) ((r8a) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                    return (r8a) arrayList.get(i);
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
                return ((x8a) arrayList.get(closestPosition)).a;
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
            i3 = gl.m;
        } else {
            i3 = 0;
        }
        int size = View.MeasureSpec.getSize(i2);
        s8a s8aVar = this.h;
        ((FrameLayout.LayoutParams) s8aVar.getLayoutParams()).topMargin = i3;
        this.n = s8aVar.getFinalHeight();
        this.b = gl.M(20.0f) + i3;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = gl.m;
        float M = (((gl.M(20.0f) + i3) + this.n) + gl.M(24.0f)) - gl.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i4 < arrayList.size()) {
                ((r8a) arrayList.get(i4)).setListBottomPadding(this.d);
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
        r8a currentPage;
        float f;
        if (this.y >= gl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (i >= gl.M(20.0f)) {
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
            ofFloat.addUpdateListener(new t79(this, (byte) 26));
            ofFloat.setInterpolator(gb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i > 0 && (currentPage = getCurrentPage()) != null) {
            currentPage.r.dispatchTouchEvent(gl.S());
            FrameLayout frameLayout = currentPage.c;
            if (frameLayout.getTranslationY() != 0.0f) {
                currentPage.d.A((int) frameLayout.getTranslationY(), 250L, gb.w);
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
            khb khbVar = this.r;
            ua8 w = khbVar.w();
            hhb hhbVar = khbVar.t0;
            int i3 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            s8a s8aVar = this.h;
            if (i3 == 0 && this.f != 1.0f) {
                if (khbVar.O0 != null) {
                    z77 z77Var = (z77) khbVar.O0.i.get(Utilities.j(s8aVar.getClosestPosition(), khbVar.O0.i.size() - 1, 0));
                    long b = tab.b(z77Var);
                    ImageReceiver imageReceiver = hhbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        hhbVar.c = null;
                    }
                    ahb ahbVar = khbVar.o0;
                    int i4 = z77Var.l.id;
                    khb khbVar2 = ahbVar.O0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= ahbVar.y0.size()) {
                            break;
                        } else if (b == tab.b(khbVar2.O0.f(((Integer) ((ArrayList) ahbVar.y0.get(i5)).get(0)).intValue()))) {
                            if (khbVar2.R0) {
                                i2 = (ahbVar.y0.size() - 1) - i5;
                            } else {
                                i2 = i5;
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < ((ArrayList) ahbVar.y0.get(i5)).size()) {
                                    if (((Integer) ((ArrayList) ahbVar.y0.get(i5)).get(i6)).intValue() == i4) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (ahbVar.getCurrentPeerView() != null && ahbVar.getCurrentItem() == i2) {
                                ua8 currentPeerView = ahbVar.getCurrentPeerView();
                                if (currentPeerView.z1 != i6) {
                                    currentPeerView.z1 = i6;
                                    currentPeerView.c1(false);
                                }
                            } else {
                                ahbVar.x(i2, false);
                                ua8 currentPeerView2 = ahbVar.getCurrentPeerView();
                                if (currentPeerView2 != null) {
                                    ubb ubbVar = (ubb) currentPeerView2.getParent();
                                    ubbVar.a(true);
                                    ArrayList arrayList = ahbVar.y0;
                                    ua8 ua8Var = ubbVar.a;
                                    long j = ubbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = ubbVar.c;
                                        ua8Var.r1 = j;
                                        ua8Var.p1 = arrayList2;
                                        ua8Var.e0(i6);
                                    } else {
                                        ua8Var.P0(i6, j);
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                } else if (w != null && w.z1 != (closestPosition = s8aVar.getClosestPosition())) {
                    w.z1 = closestPosition;
                    w.c1(false);
                }
                s8aVar.d.abortAnimation();
                ValueAnimator valueAnimator = s8aVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    s8aVar.N = null;
                }
                s8aVar.c(s8aVar.L, false, true);
            }
            if (w != null) {
                z98 z98Var = w.S0;
                s8aVar.a = z98Var.getTop();
                s8aVar.b = z98Var.getMeasuredWidth();
                s8aVar.c = z98Var.getMeasuredHeight();
            }
            s8aVar.setProgressToOpen(this.f);
            t8a t8aVar = this.F;
            if (t8aVar.x0 && this.f != 1.0f) {
                t8aVar.onTouchEvent(gl.S());
            }
            if (this.f == 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            if (this.f != 1.0f) {
                t8aVar.x0 = false;
            }
        }
    }
}
