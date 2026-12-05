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
public final class zaa extends FrameLayout {
    public long E;
    public final uaa F;
    public final ArrayList G;
    public final ArrayList H;
    public final faa I;
    public float J;
    public final waa a;
    public float b;
    public float c;
    public float d;
    public final xaa e;
    public float f;
    public final taa h;
    public float n;
    public final ujb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public zaa(ujb ujbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new faa();
        w73 w73Var = ujbVar.E;
        this.r = ujbVar;
        taa taaVar = new taa(this, ujbVar, getContext());
        this.h = taaVar;
        Drawable e = a10.e(context, 2131232752);
        this.s = e;
        jwb.x(this, e, lvb.h5, w73Var, PorterDuff.Mode.MULTIPLY);
        xaa xaaVar = new xaa(this, context);
        this.e = xaaVar;
        uaa uaaVar = new uaa(this, context);
        this.F = uaaVar;
        uaaVar.b(new yv(this, (byte) 4));
        waa waaVar = new waa(this, ujbVar, context);
        this.a = waaVar;
        uaaVar.setAdapter(waaVar);
        xaaVar.addView(uaaVar, j0f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(taaVar, j0f.c(-1.0f, -1));
        addView(xaaVar);
        setVisibility(4);
    }

    public float getCurrentTopOffset() {
        float f = this.d;
        raa currentPage = getCurrentPage();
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
        ArrayList E = kh7.s1(this.r.h).g0.E(nic.h(nic.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ?? obj2 = new Object();
                obj2.b = (ldb) E.get(i3);
                arrayList2.add(obj2);
            }
        }
        taa taaVar = this.h;
        ArrayList arrayList3 = taaVar.H;
        ArrayList arrayList4 = taaVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        taaVar.d();
        if (taaVar.getMeasuredHeight() > 0) {
            taaVar.c(i, false, false);
        } else {
            taaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((y9a) arrayList3.get(i4)).a(((y9a) arrayList3.get(i4)).b);
        }
        uaa uaaVar = this.F;
        uaaVar.setAdapter(null);
        waa waaVar = this.a;
        uaaVar.setAdapter(waaVar);
        waaVar.g();
        uaaVar.setCurrentItem(i);
    }

    public y9a getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public raa getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                if (((Integer) ((raa) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                    return (raa) arrayList.get(i);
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
                return ((yaa) arrayList.get(closestPosition)).a;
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
            i3 = pl.m;
        } else {
            i3 = 0;
        }
        int size = View.MeasureSpec.getSize(i2);
        taa taaVar = this.h;
        ((FrameLayout.LayoutParams) taaVar.getLayoutParams()).topMargin = i3;
        this.n = taaVar.getFinalHeight();
        this.b = pl.M(20.0f) + i3;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = pl.m;
        float M = (((pl.M(20.0f) + i3) + this.n) + pl.M(24.0f)) - pl.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i4 < arrayList.size()) {
                ((raa) arrayList.get(i4)).setListBottomPadding(this.d);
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
        raa currentPage;
        float f;
        if (this.y >= pl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (i >= pl.M(20.0f)) {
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
            ofFloat.addUpdateListener(new saa(this, (byte) 0));
            ofFloat.setInterpolator(hb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i > 0 && (currentPage = getCurrentPage()) != null) {
            currentPage.r.dispatchTouchEvent(pl.S());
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
            ujb ujbVar = this.r;
            wc8 x = ujbVar.x();
            rjb rjbVar = ujbVar.t0;
            int i3 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            taa taaVar = this.h;
            if (i3 == 0 && this.f != 1.0f) {
                if (ujbVar.O0 != null) {
                    e97 e97Var = (e97) ujbVar.O0.i.get(Utilities.j(taaVar.getClosestPosition(), ujbVar.O0.i.size() - 1, 0));
                    long b = fdb.b(e97Var);
                    ImageReceiver imageReceiver = rjbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        rjbVar.c = null;
                    }
                    kjb kjbVar = ujbVar.o0;
                    int i4 = e97Var.l.id;
                    ujb ujbVar2 = kjbVar.O0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= kjbVar.y0.size()) {
                            break;
                        } else if (b == fdb.b(ujbVar2.O0.f(((Integer) ((ArrayList) kjbVar.y0.get(i5)).get(0)).intValue()))) {
                            if (ujbVar2.R0) {
                                i2 = (kjbVar.y0.size() - 1) - i5;
                            } else {
                                i2 = i5;
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < ((ArrayList) kjbVar.y0.get(i5)).size()) {
                                    if (((Integer) ((ArrayList) kjbVar.y0.get(i5)).get(i6)).intValue() == i4) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (kjbVar.getCurrentPeerView() != null && kjbVar.getCurrentItem() == i2) {
                                wc8 currentPeerView = kjbVar.getCurrentPeerView();
                                if (currentPeerView.D1 != i6) {
                                    currentPeerView.D1 = i6;
                                    currentPeerView.e1(false);
                                }
                            } else {
                                kjbVar.x(i2, false);
                                wc8 currentPeerView2 = kjbVar.getCurrentPeerView();
                                if (currentPeerView2 != null) {
                                    geb gebVar = (geb) currentPeerView2.getParent();
                                    gebVar.a(true);
                                    ArrayList arrayList = kjbVar.y0;
                                    wc8 wc8Var = gebVar.a;
                                    long j = gebVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = gebVar.c;
                                        wc8Var.v1 = j;
                                        wc8Var.t1 = arrayList2;
                                        wc8Var.g0(i6);
                                    } else {
                                        wc8Var.R0(i6, j);
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                } else if (x != null && x.D1 != (closestPosition = taaVar.getClosestPosition())) {
                    x.D1 = closestPosition;
                    x.e1(false);
                }
                taaVar.d.abortAnimation();
                ValueAnimator valueAnimator = taaVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    taaVar.N = null;
                }
                taaVar.c(taaVar.L, false, true);
            }
            if (x != null) {
                dc8 dc8Var = x.W0;
                taaVar.a = dc8Var.getTop();
                taaVar.b = dc8Var.getMeasuredWidth();
                taaVar.c = dc8Var.getMeasuredHeight();
            }
            taaVar.setProgressToOpen(this.f);
            uaa uaaVar = this.F;
            if (uaaVar.x0 && this.f != 1.0f) {
                uaaVar.onTouchEvent(pl.S());
            }
            if (this.f == 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            if (this.f != 1.0f) {
                uaaVar.x0 = false;
            }
        }
    }
}
