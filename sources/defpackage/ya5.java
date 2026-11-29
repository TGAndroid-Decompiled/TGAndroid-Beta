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
public final class ya5 extends t99 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final db5 N;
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

    public ya5(db5 db5Var, LaunchActivity launchActivity) {
        this.N = db5Var;
        this.c = launchActivity;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i != 3 && i != 4 && i != 5 && i != 6) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        db5 db5Var = this.N;
        ArrayList arrayList = db5Var.j2;
        be2 be2Var = db5Var.T2;
        if (be2Var != null && !be2Var.k() && !db5Var.l2) {
            this.x = -1;
            this.y = -1;
            this.E = -1;
            this.J = -1;
            this.K = -1;
            this.L = -1;
            boolean z = false;
            this.G = 0;
            if (db5Var.T2.d.h(s67.B1(db5Var.u2)) >= 0) {
                z = true;
            }
            this.M = z;
            if (db5Var.h1()) {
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
            if (!arrayList.isEmpty() && db5Var.H0() && db5Var.T2.b.participants_count > ye7.t1(db5Var.n1.a).m4.U0.f()) {
                int i4 = this.G;
                this.G = i4 + 1;
                this.K = i4;
            }
            int i5 = this.G;
            this.d = i5;
            int size2 = db5Var.T2.g.size() + i5;
            this.G = size2;
            this.e = size2;
            if (db5Var.T2.j.isEmpty()) {
                this.f = -1;
                this.h = -1;
            } else {
                int i6 = this.G;
                this.f = i6;
                int size3 = db5Var.T2.j.size() + i6;
                this.G = size3;
                this.h = size3;
            }
            if (db5Var.T2.m.isEmpty()) {
                this.n = -1;
                this.r = -1;
            } else {
                int i7 = this.G;
                this.n = i7;
                int size4 = db5Var.T2.m.size() + i7;
                this.G = size4;
                this.r = size4;
            }
            if (db5Var.T2.l.isEmpty()) {
                this.s = -1;
                this.w = -1;
            } else {
                int i8 = this.G;
                this.s = i8;
                int size5 = db5Var.T2.l.size() + i8;
                this.G = size5;
                this.w = size5;
            }
            if (db5Var.h1()) {
                int i9 = this.G;
                this.y = i9;
                this.G = i9 + 2;
                this.E = i9 + 1;
            } else if (((!de2.T(db5Var.S2) || ((chat2 = db5Var.S2) != null && chat2.megagroup)) && de2.B(db5Var.S2)) || (de2.T(db5Var.S2) && (chat = db5Var.S2) != null && !chat.megagroup && de2.t0(chat))) {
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
    public final void l(int i, int i2) {
        E();
        super.l(i, i2);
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
    public final void t(defpackage.xa9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ya5.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        int i2;
        w72 w72Var;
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
                            db5 db5Var = this.N;
                            if (i != 6) {
                                if (i != 7) {
                                    w72Var = new View(launchActivity);
                                } else {
                                    if (db5Var.i2 == null) {
                                        db5Var.i2 = new ra5();
                                    }
                                    tbVar = new tb(launchActivity, db5Var.i2);
                                }
                            } else {
                                TextView textView = new TextView(launchActivity);
                                textView.setTextColor(-8682615);
                                textView.setTextSize(1, 13.0f);
                                textView.setGravity(1);
                                textView.setPadding(0, 0, 0, hm.L(10.0f));
                                boolean W = de2.W(db5Var.S2);
                                k5 k5Var = db5Var.n1;
                                if (W) {
                                    textView.setText(nd6.a0(null, null, 2131743069, nd6.G(ye7.t1(k5Var.a).m4.U0.f(), "Participants", new Object[0])));
                                    tbVar = textView;
                                } else {
                                    textView.setText(nd6.a0(null, null, 2131742845, nd6.G(ye7.t1(k5Var.a).m4.U0.f(), "Members", new Object[0])));
                                    tbVar = textView;
                                }
                            }
                        } else {
                            w72Var = new w72(launchActivity, (byte) 9);
                        }
                    } else {
                        tbVar = new xa5(this, launchActivity);
                    }
                } else {
                    ?? frameLayout = new FrameLayout(launchActivity);
                    frameLayout.n = brb.ih;
                    Paint paint = new Paint();
                    frameLayout.h = paint;
                    paint.setColor(brb.w0(null, brb.Xg, false));
                    frameLayout.e = new rc0((wqb) null);
                    df0 df0Var = new df0(launchActivity);
                    frameLayout.a = df0Var;
                    df0Var.setRoundRadius(hm.L(24.0f));
                    boolean z = nd6.a0;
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
                    frameLayout.addView(df0Var, dve.d(46, 46.0f, i9, f, 6.0f, f2, 0.0f));
                    yoa yoaVar = new yoa(launchActivity);
                    frameLayout.b = yoaVar;
                    asb.W(yoaVar, brb.eh, null);
                    yoaVar.setTypeface(hm.o());
                    yoaVar.setTextSize(16);
                    if (nd6.a0) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    yoaVar.setGravity(i4 | 48);
                    boolean z2 = nd6.a0;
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
                    frameLayout.addView(yoaVar, dve.d(-1, 20.0f, i10, f3, 10.0f, f4, 0.0f));
                    yoa yoaVar2 = new yoa(launchActivity);
                    frameLayout.c = yoaVar2;
                    yoaVar2.setTextSize(15);
                    if (nd6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    yoaVar2.setGravity(i6 | 48);
                    yoaVar2.setTextColor(brb.w0(null, frameLayout.n, false));
                    yoaVar2.l(nd6.M0(2131748827, null), false);
                    boolean z3 = nd6.a0;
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
                    frameLayout.addView(yoaVar2, dve.d(-1, 20.0f, i11, f5, 32.0f, f6, 0.0f));
                    ImageView imageView = new ImageView(launchActivity);
                    frameLayout.d = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setImageResource(2131232198);
                    imageView.setImportantForAccessibility(2);
                    imageView.setPadding(0, 0, hm.L(4.0f), 0);
                    imageView.setColorFilter(new PorterDuffColorFilter(brb.w0(null, frameLayout.n, false), PorterDuff.Mode.MULTIPLY));
                    if (!nd6.a0) {
                        i8 = 5;
                    }
                    frameLayout.addView(imageView, dve.d(48, -1.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                    frameLayout.setWillNotDraw(false);
                    frameLayout.setFocusable(true);
                    w72Var = frameLayout;
                }
            } else {
                tbVar = new va5(this, launchActivity);
            }
            w72Var = tbVar;
        } else {
            ?? frameLayout2 = new FrameLayout(launchActivity);
            frameLayout2.h = 67;
            frameLayout2.n = (byte) 18;
            Paint paint2 = new Paint();
            frameLayout2.r = paint2;
            paint2.setColor(brb.w0(null, brb.Xg, false));
            frameLayout2.e = (byte) 23;
            yoa yoaVar3 = new yoa(launchActivity);
            frameLayout2.a = yoaVar3;
            asb.W(yoaVar3, brb.G6, null);
            yoaVar3.setTextSize(16);
            if (nd6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            yoaVar3.setGravity(i2);
            yoaVar3.setImportantForAccessibility(2);
            frameLayout2.addView(yoaVar3);
            yoa yoaVar4 = new yoa(launchActivity);
            frameLayout2.b = yoaVar4;
            asb.W(yoaVar4, brb.I6, null);
            yoaVar4.setTextSize(16);
            if (!nd6.a0) {
                i8 = 5;
            }
            yoaVar4.setGravity(i8);
            yoaVar4.setImportantForAccessibility(2);
            frameLayout2.addView(yoaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            frameLayout2.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            asb.s(imageView2, brb.m6, null, PorterDuff.Mode.MULTIPLY);
            frameLayout2.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            frameLayout2.d = imageView3;
            imageView3.setScaleType(scaleType);
            frameLayout2.addView(imageView3);
            frameLayout2.setFocusable(true);
            w72Var = frameLayout2;
        }
        return ow6.h(w72Var, w72Var, -1, -2);
    }

    @Override
    public final void y(xa9 xa9Var) {
        int i;
        int i2;
        w95 w95Var = this.N.H1;
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        boolean z = false;
        if (i3 == 1) {
            td5 td5Var = (td5) view;
            if (w95Var.getTag() != null) {
                i2 = brb.ih;
            } else {
                i2 = brb.dh;
            }
            td5Var.f(i2, brb.w0(null, i2, false));
            if (xa9Var.b() != this.G - 2) {
                z = true;
            }
            td5Var.setDrawDivider(z);
        } else if (i3 == 2) {
            lb5 lb5Var = (lb5) view;
            if (w95Var.getTag() != null) {
                i = brb.ih;
            } else {
                i = brb.dh;
            }
            lb5Var.a(i, brb.w0(null, i, false));
            if (xa9Var.b() != this.G - 2) {
                z = true;
            }
            lb5Var.setDrawDivider(z);
        }
    }
}
