package defpackage;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class yc5 extends kc9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final dd5 N;
    public final LaunchActivity c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public yc5(dd5 dd5Var, LaunchActivity launchActivity) {
        this.N = dd5Var;
        this.c = launchActivity;
    }

    @Override
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        if (i != 3 && i != 4 && i != 5 && i != 6) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        dd5 dd5Var = this.N;
        ArrayList arrayList = dd5Var.f2;
        le2 le2Var = dd5Var.P2;
        if (le2Var != null && !le2Var.k() && !dd5Var.h2) {
            this.x = -1;
            this.y = -1;
            this.E = -1;
            this.J = -1;
            this.K = -1;
            this.L = -1;
            boolean z = false;
            this.G = 0;
            if (dd5Var.P2.d.h(s87.B1(dd5Var.q2)) >= 0) {
                z = true;
            }
            this.M = z;
            if (dd5Var.b1()) {
                int i = this.G;
                this.G = i + 1;
                this.L = i;
            }
            int i2 = this.G;
            this.H = i2;
            int size = arrayList.size() + i2;
            this.G = size;
            this.I = size;
            if (arrayList.size() > 0) {
                int i3 = this.G;
                this.G = i3 + 1;
                this.J = i3;
            }
            if (!arrayList.isEmpty() && dd5Var.B0() && dd5Var.P2.b.participants_count > yg7.s1(dd5Var.j1.a).l4.W0.f()) {
                int i4 = this.G;
                this.G = i4 + 1;
                this.K = i4;
            }
            int i5 = this.G;
            this.d = i5;
            int size2 = dd5Var.P2.g.size() + i5;
            this.G = size2;
            this.e = size2;
            if (dd5Var.P2.j.isEmpty()) {
                this.f = -1;
                this.h = -1;
            } else {
                int i6 = this.G;
                this.f = i6;
                int size3 = dd5Var.P2.j.size() + i6;
                this.G = size3;
                this.h = size3;
            }
            if (dd5Var.P2.m.isEmpty()) {
                this.n = -1;
                this.r = -1;
            } else {
                int i7 = this.G;
                this.n = i7;
                int size4 = dd5Var.P2.m.size() + i7;
                this.G = size4;
                this.r = size4;
            }
            if (dd5Var.P2.l.isEmpty()) {
                this.s = -1;
                this.w = -1;
            } else {
                int i8 = this.G;
                this.s = i8;
                int size5 = dd5Var.P2.l.size() + i8;
                this.G = size5;
                this.w = size5;
            }
            if (dd5Var.b1()) {
                int i9 = this.G;
                this.y = i9;
                this.G = i9 + 2;
                this.E = i9 + 1;
            } else if (((!ne2.T(dd5Var.O2) || ((chat2 = dd5Var.O2) != null && chat2.megagroup)) && ne2.B(dd5Var.O2)) || (ne2.T(dd5Var.O2) && (chat = dd5Var.O2) != null && !chat.megagroup && ne2.t0(chat))) {
                int i10 = this.G;
                this.G = i10 + 1;
                this.x = i10;
            }
            int i11 = this.G;
            this.G = i11 + 1;
            this.F = i11;
        }
    }

    @Override
    public final int b() {
        return this.G;
    }

    @Override
    public final int d(int i) {
        if (i == this.F) {
            return 3;
        }
        if (i != this.x && i != this.y && i != this.E) {
            if (i == this.J) {
                return 5;
            }
            if (i >= this.d && i < this.e) {
                return 1;
            }
            if (i >= this.H && i < this.I) {
                return 4;
            }
            if (i == this.K) {
                return 6;
            }
            if (i == this.L) {
                return 7;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void f() {
        E();
        super.f();
    }

    @Override
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
    }

    @Override
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    @Override
    public final void t(defpackage.od9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc5.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        int i2;
        h82 h82Var;
        tb tbVar;
        int i3;
        float f;
        float f2;
        int i4;
        int i5;
        float f3;
        float f4;
        int i6;
        int i7;
        float f5;
        float f6;
        int i8 = 3;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            dd5 dd5Var = this.N;
                            if (i != 6) {
                                if (i != 7) {
                                    h82Var = new View(launchActivity);
                                } else {
                                    if (dd5Var.e2 == null) {
                                        dd5Var.e2 = new rc5();
                                    }
                                    tbVar = new tb(launchActivity, dd5Var.e2);
                                }
                            } else {
                                TextView textView = new TextView(launchActivity);
                                textView.setTextColor(-8682615);
                                textView.setTextSize(1, 13.0f);
                                textView.setGravity(1);
                                textView.setPadding(0, 0, 0, ol.M(10.0f));
                                boolean W = ne2.W(dd5Var.O2);
                                k5 k5Var = dd5Var.j1;
                                if (W) {
                                    textView.setText(of6.a0(null, null, 2131743087, of6.G(yg7.s1(k5Var.a).l4.W0.f(), "Participants", new Object[0])));
                                    tbVar = textView;
                                } else {
                                    textView.setText(of6.a0(null, null, 2131742863, of6.G(yg7.s1(k5Var.a).l4.W0.f(), "Members", new Object[0])));
                                    tbVar = textView;
                                }
                            }
                        } else {
                            h82Var = new h82(launchActivity, (byte) 9);
                        }
                    } else {
                        tbVar = new xc5(this, launchActivity);
                    }
                } else {
                    ?? frameLayout = new FrameLayout(launchActivity);
                    frameLayout.n = wtb.ih;
                    Paint paint = new Paint();
                    frameLayout.h = paint;
                    paint.setColor(wtb.w0(null, wtb.Xg, false));
                    frameLayout.e = new oc0((rtb) null);
                    af0 af0Var = new af0(launchActivity);
                    frameLayout.a = af0Var;
                    af0Var.setRoundRadius(ol.M(24.0f));
                    boolean z = of6.a0;
                    if (z) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    int i9 = i3 | 48;
                    if (z) {
                        f = 0.0f;
                    } else {
                        f = 11.0f;
                    }
                    if (z) {
                        f2 = 11.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    frameLayout.addView(af0Var, sye.d(46, 46.0f, i9, f, 6.0f, f2, 0.0f));
                    tra traVar = new tra(launchActivity);
                    frameLayout.b = traVar;
                    uub.W(traVar, wtb.eh, null);
                    traVar.setTypeface(ol.o());
                    traVar.setTextSize(16);
                    if (of6.a0) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    traVar.setGravity(i4 | 48);
                    boolean z2 = of6.a0;
                    if (z2) {
                        i5 = 5;
                    } else {
                        i5 = 3;
                    }
                    int i10 = i5 | 48;
                    if (z2) {
                        f3 = 54.0f;
                    } else {
                        f3 = 67.0f;
                    }
                    if (z2) {
                        f4 = 67.0f;
                    } else {
                        f4 = 54.0f;
                    }
                    frameLayout.addView(traVar, sye.d(-1, 20.0f, i10, f3, 10.0f, f4, 0.0f));
                    tra traVar2 = new tra(launchActivity);
                    frameLayout.c = traVar2;
                    traVar2.setTextSize(15);
                    if (of6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    traVar2.setGravity(i6 | 48);
                    traVar2.setTextColor(wtb.w0(null, frameLayout.n, false));
                    traVar2.l(of6.M0(2131748851, null), false);
                    boolean z3 = of6.a0;
                    if (z3) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    int i11 = i7 | 48;
                    if (z3) {
                        f5 = 54.0f;
                    } else {
                        f5 = 67.0f;
                    }
                    if (z3) {
                        f6 = 67.0f;
                    } else {
                        f6 = 54.0f;
                    }
                    frameLayout.addView(traVar2, sye.d(-1, 20.0f, i11, f5, 32.0f, f6, 0.0f));
                    ImageView imageView = new ImageView(launchActivity);
                    frameLayout.d = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setImageResource(2131232200);
                    imageView.setImportantForAccessibility(2);
                    imageView.setPadding(0, 0, ol.M(4.0f), 0);
                    imageView.setColorFilter(new PorterDuffColorFilter(wtb.w0(null, frameLayout.n, false), PorterDuff.Mode.MULTIPLY));
                    if (!of6.a0) {
                        i8 = 5;
                    }
                    frameLayout.addView(imageView, sye.d(48, -1.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                    frameLayout.setWillNotDraw(false);
                    frameLayout.setFocusable(true);
                    h82Var = frameLayout;
                }
            } else {
                tbVar = new vc5(this, launchActivity);
            }
            h82Var = tbVar;
        } else {
            ?? frameLayout2 = new FrameLayout(launchActivity);
            frameLayout2.h = 67;
            frameLayout2.n = (byte) 18;
            Paint paint2 = new Paint();
            frameLayout2.r = paint2;
            paint2.setColor(wtb.w0(null, wtb.Xg, false));
            frameLayout2.e = (byte) 23;
            tra traVar3 = new tra(launchActivity);
            frameLayout2.a = traVar3;
            uub.W(traVar3, wtb.G6, null);
            traVar3.setTextSize(16);
            if (of6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            traVar3.setGravity(i2);
            traVar3.setImportantForAccessibility(2);
            frameLayout2.addView(traVar3);
            tra traVar4 = new tra(launchActivity);
            frameLayout2.b = traVar4;
            uub.W(traVar4, wtb.I6, null);
            traVar4.setTextSize(16);
            if (!of6.a0) {
                i8 = 5;
            }
            traVar4.setGravity(i8);
            traVar4.setImportantForAccessibility(2);
            frameLayout2.addView(traVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            frameLayout2.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            uub.s(imageView2, wtb.m6, null, PorterDuff.Mode.MULTIPLY);
            frameLayout2.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            frameLayout2.d = imageView3;
            imageView3.setScaleType(scaleType);
            frameLayout2.addView(imageView3);
            frameLayout2.setFocusable(true);
            h82Var = frameLayout2;
        }
        return my6.h(h82Var, h82Var, -1, -2);
    }

    @Override
    public final void y(od9 od9Var) {
        int i;
        int i2;
        wb5 wb5Var = this.N.D1;
        int i3 = od9Var.f;
        View view = od9Var.a;
        boolean z = false;
        if (i3 == 1) {
            tf5 tf5Var = (tf5) view;
            if (wb5Var.getTag() != null) {
                i2 = wtb.ih;
            } else {
                i2 = wtb.dh;
            }
            tf5Var.f(i2, wtb.w0(null, i2, false));
            if (od9Var.b() != this.G - 2) {
                z = true;
            }
            tf5Var.setDrawDivider(z);
        } else if (i3 == 2) {
            ld5 ld5Var = (ld5) view;
            if (wb5Var.getTag() != null) {
                i = wtb.ih;
            } else {
                i = wtb.dh;
            }
            ld5Var.a(i, wtb.w0(null, i, false));
            if (od9Var.b() != this.G - 2) {
                z = true;
            }
            ld5Var.setDrawDivider(z);
        }
    }
}
