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
public final class xba extends FrameLayout {
    public long E;
    public final sba F;
    public final ArrayList G;
    public final ArrayList H;
    public final eba I;
    public float J;
    public final uba a;
    public float b;
    public float c;
    public float d;
    public final vba e;
    public float f;
    public final rba h;
    public float n;
    public final ukb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public xba(ukb ukbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new eba();
        e83 e83Var = ukbVar.E;
        this.r = ukbVar;
        rba rbaVar = new rba(this, ukbVar, getContext());
        this.h = rbaVar;
        Drawable e = j10.e(context, 2131232755);
        this.s = e;
        hxb.x(this, e, jwb.h5, e83Var, PorterDuff.Mode.MULTIPLY);
        vba vbaVar = new vba(this, context);
        this.e = vbaVar;
        sba sbaVar = new sba(this, context);
        this.F = sbaVar;
        sbaVar.b(new hw(this, (byte) 4));
        uba ubaVar = new uba(this, ukbVar, context);
        this.a = ubaVar;
        sbaVar.setAdapter(ubaVar);
        vbaVar.addView(sbaVar, b1f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(rbaVar, b1f.c(-1.0f, -1));
        addView(vbaVar);
        setVisibility(4);
    }

    public float getCurrentTopOffset() {
        float f = this.d;
        qba currentPage = getCurrentPage();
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
        ArrayList E = li7.s1(this.r.h).g0.E(djc.h(djc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ?? obj2 = new Object();
                obj2.b = (leb) E.get(i3);
                arrayList2.add(obj2);
            }
        }
        rba rbaVar = this.h;
        ArrayList arrayList3 = rbaVar.H;
        ArrayList arrayList4 = rbaVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        rbaVar.d();
        if (rbaVar.getMeasuredHeight() > 0) {
            rbaVar.c(i, false, false);
        } else {
            rbaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((xaa) arrayList3.get(i4)).a(((xaa) arrayList3.get(i4)).b);
        }
        sba sbaVar = this.F;
        sbaVar.setAdapter(null);
        uba ubaVar = this.a;
        sbaVar.setAdapter(ubaVar);
        ubaVar.g();
        sbaVar.setCurrentItem(i);
    }

    public xaa getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public qba getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                if (((Integer) ((qba) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                    return (qba) arrayList.get(i);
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
                return ((wba) arrayList.get(closestPosition)).a;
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
            i3 = am.m;
        } else {
            i3 = 0;
        }
        int size = View.MeasureSpec.getSize(i2);
        rba rbaVar = this.h;
        ((FrameLayout.LayoutParams) rbaVar.getLayoutParams()).topMargin = i3;
        this.n = rbaVar.getFinalHeight();
        this.b = am.M(20.0f) + i3;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = am.m;
        float M = (((am.M(20.0f) + i3) + this.n) + am.M(24.0f)) - am.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i4 < arrayList.size()) {
                ((qba) arrayList.get(i4)).setListBottomPadding(this.d);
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
        qba currentPage;
        float f;
        if (this.y >= am.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (i >= am.M(20.0f)) {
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
            ofFloat.addUpdateListener(new oaa(this, (byte) 2));
            ofFloat.setInterpolator(jb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i > 0 && (currentPage = getCurrentPage()) != null) {
            currentPage.r.dispatchTouchEvent(am.S());
            FrameLayout frameLayout = currentPage.c;
            if (frameLayout.getTranslationY() != 0.0f) {
                currentPage.d.A((int) frameLayout.getTranslationY(), 250L, jb.w);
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
            ukb ukbVar = this.r;
            zd8 w = ukbVar.w();
            rkb rkbVar = ukbVar.t0;
            int i3 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            rba rbaVar = this.h;
            if (i3 == 0 && this.f != 1.0f) {
                if (ukbVar.O0 != null) {
                    ca7 ca7Var = (ca7) ukbVar.O0.i.get(Utilities.j(rbaVar.getClosestPosition(), ukbVar.O0.i.size() - 1, 0));
                    long b = feb.b(ca7Var);
                    ImageReceiver imageReceiver = rkbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        rkbVar.c = null;
                    }
                    kkb kkbVar = ukbVar.o0;
                    int i4 = ca7Var.l.id;
                    ukb ukbVar2 = kkbVar.O0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= kkbVar.y0.size()) {
                            break;
                        } else if (b == feb.b(ukbVar2.O0.f(((Integer) ((ArrayList) kkbVar.y0.get(i5)).get(0)).intValue()))) {
                            if (ukbVar2.R0) {
                                i2 = (kkbVar.y0.size() - 1) - i5;
                            } else {
                                i2 = i5;
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < ((ArrayList) kkbVar.y0.get(i5)).size()) {
                                    if (((Integer) ((ArrayList) kkbVar.y0.get(i5)).get(i6)).intValue() == i4) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (kkbVar.getCurrentPeerView() != null && kkbVar.getCurrentItem() == i2) {
                                zd8 currentPeerView = kkbVar.getCurrentPeerView();
                                if (currentPeerView.j1 != i6) {
                                    currentPeerView.j1 = i6;
                                    currentPeerView.W0(false);
                                }
                            } else {
                                kkbVar.x(i2, false);
                                zd8 currentPeerView2 = kkbVar.getCurrentPeerView();
                                if (currentPeerView2 != null) {
                                    ffb ffbVar = (ffb) currentPeerView2.getParent();
                                    ffbVar.a(true);
                                    ArrayList arrayList = kkbVar.y0;
                                    zd8 zd8Var = ffbVar.a;
                                    long j = ffbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = ffbVar.c;
                                        zd8Var.b1 = j;
                                        zd8Var.Z0 = arrayList2;
                                        zd8Var.Y(i6);
                                    } else {
                                        zd8Var.J0(i6, j);
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                } else if (w != null && w.j1 != (closestPosition = rbaVar.getClosestPosition())) {
                    w.j1 = closestPosition;
                    w.W0(false);
                }
                rbaVar.d.abortAnimation();
                ValueAnimator valueAnimator = rbaVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    rbaVar.N = null;
                }
                rbaVar.c(rbaVar.L, false, true);
            }
            if (w != null) {
                fd8 fd8Var = w.C0;
                rbaVar.a = fd8Var.getTop();
                rbaVar.b = fd8Var.getMeasuredWidth();
                rbaVar.c = fd8Var.getMeasuredHeight();
            }
            rbaVar.setProgressToOpen(this.f);
            sba sbaVar = this.F;
            if (sbaVar.x0 && this.f != 1.0f) {
                sbaVar.onTouchEvent(am.S());
            }
            if (this.f == 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            if (this.f != 1.0f) {
                sbaVar.x0 = false;
            }
        }
    }
}
