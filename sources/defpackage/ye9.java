package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class ye9 {
    public int A;
    public final ImageReceiver B;
    public final cn C;
    public int D;
    public final a03 E;
    public final uo F;
    public final uo G;
    public boolean H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public final boolean P;
    public boolean Q;
    public boolean R;
    public he0 S;
    public ArrayList T;
    public final int U;
    public final View V;
    public final ule W;
    public final m61 X;
    public final w9b Y;
    public final ic9 Z;
    public final TLRPC.ReactionCount a;
    public byte b;
    public int c;
    public int d;
    public boolean d0;
    public int e;
    public ImageReceiver e0;
    public int f;
    public cn f0;
    public int g;
    public int h;
    public final int i;
    public final int j;
    public final boolean l;
    public boolean m;
    public final String n;
    public boolean o;
    public boolean p;
    public final TLRPC.Reaction q;
    public final af9 r;
    public boolean t;
    public final String u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;
    public boolean k = true;
    public final Rect s = new Rect();
    public final RectF a0 = new RectF();
    public final RectF b0 = new RectF();
    private final Path c0 = new Path();

    public ye9(ye9 ye9Var, int i, View view, TLRPC.ReactionCount reactionCount, boolean z, ule uleVar) {
        w9b w9bVar;
        ic9 ic9Var;
        wo woVar = new wo(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new m61(view);
        this.W = uleVar;
        this.R = z;
        if (ye9Var != null) {
            this.E = ye9Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new a03(null, view, false);
        }
        if (this.F == null) {
            uo uoVar = new uo(true, true, true);
            this.F = uoVar;
            uoVar.L = true;
            uoVar.n(0.4f, 320L, i63.h);
            uoVar.w(nm.M(13.0f));
            uoVar.setCallback(woVar);
            uoVar.x(nm.o());
            uoVar.N = nm.q.x;
        }
        if (this.G == null) {
            uo uoVar2 = new uo(false, false, false, true, false);
            this.G = uoVar2;
            uoVar2.w(nm.M(12.0f));
            uoVar2.setCallback(woVar);
            uoVar2.x(nm.o());
            uoVar2.N = nm.q.x;
            uoVar2.B = 0.35f;
        }
        this.a = reactionCount;
        TLRPC.Reaction reaction = reactionCount.reaction;
        this.q = reaction;
        af9 e = af9.e(reaction);
        this.r = e;
        int i2 = reactionCount.count;
        this.v = i2;
        this.o = reactionCount.chosen;
        this.i = i2;
        this.j = reactionCount.chosen_order;
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            this.n = "stars";
        } else if (reaction instanceof TLRPC.TL_reactionEmoji) {
            this.n = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
        } else if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            this.n = Long.toString(((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
        } else {
            gn4.h("unsupported");
            throw null;
        }
        this.B.n0(view);
        this.P = reactionCount.chosen;
        a03 a03Var = this.E;
        a03Var.E = false;
        a03Var.a = true;
        if (reaction != null) {
            if (e.a) {
                this.l = true;
                if (tuh.e(8200)) {
                    if (ye9Var != null && (ic9Var = ye9Var.Z) != null) {
                        this.Z = ic9Var;
                    } else {
                        ic9Var = new ic9(2131624230, nm.M(40.0f), nm.M(40.0f));
                        this.Z = ic9Var;
                    }
                    this.B.e0(ic9Var);
                } else {
                    this.B.e0(a.b.getResources().getDrawable(2131232790).mutate());
                }
                if (ye9Var == null || (w9bVar = ye9Var.Y) == null) {
                    w9bVar = new w9b(1, apa.o() == 2 ? 18 : 8);
                }
                this.Y = w9bVar;
            } else if (e.f != null) {
                lsb lsbVar = (lsb) zz6.e0(i).r.get(e.f);
                if (lsbVar != null) {
                    this.B.b0(au5.b(lsbVar.center_icon), "40_40_lastreactframe", bt3.f(lsbVar.static_icon, yle.U6, 1.0f, null), "webp", lsbVar, 1);
                }
            } else if (e.g != 0) {
                this.C = new cn(i(), i, e.g);
            }
        }
        this.E.d(nm.M(26.0f), nm.M(100.0f));
        this.E.e = bf9.W;
        if (z) {
            String N1 = mk7.w1(i).N1(reaction);
            this.u = N1;
            this.t = !TextUtils.isEmpty(N1);
        }
        boolean z2 = this.t;
        uo uoVar3 = this.F;
        if (z2) {
            uoVar3.t(oz3.m(this.u, uoVar3.a.getFontMetricsInt(), false, null, 0), !fj6.a0, true);
            boolean z3 = this instanceof k6a;
            a03 a03Var2 = this.E;
            if (z3) {
                a03Var2.c(this.v, false);
            } else {
                a03Var2.c(0, false);
            }
        } else {
            if (uoVar3 != null) {
                uoVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        a03 a03Var3 = this.E;
        a03Var3.G = (byte) 2;
        a03Var3.y = 3;
    }

    public final void a() {
        this.d0 = true;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
        he0 he0Var = this.S;
        if (he0Var != null) {
            he0Var.e();
        }
        cn cnVar = this.C;
        if (cnVar != null) {
            cnVar.b(this.V);
        }
    }

    public final void b() {
        this.d0 = false;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
        he0 he0Var = this.S;
        if (he0Var != null) {
            he0Var.f();
        }
        cn cnVar = this.C;
        if (cnVar != null) {
            cnVar.o(this.V);
        }
        c();
    }

    public final void c() {
        ImageReceiver imageReceiver = this.e0;
        if (imageReceiver != null || this.f0 != null) {
            if (imageReceiver != null) {
                imageReceiver.J();
                this.e0 = null;
            } else if (this.f0 != null) {
                View view = this.V;
                if (view != null && (view.getParent() instanceof View)) {
                    view = (View) view.getParent();
                }
                this.f0.o(view);
                this.f0 = null;
            }
        }
    }

    public final void d(android.graphics.Canvas r31, float r32, float r33, float r34, float r35, boolean r36, boolean r37, float r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye9.d(android.graphics.Canvas, float, float, float, float, boolean, boolean, float):void");
    }

    public boolean e() {
        int i = this.v;
        if ((i != 0 && (!this.R || this.t || i != 1)) || this.E.k != 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean f(Canvas canvas, float f, float f2) {
        w9b w9bVar = this.Y;
        if (w9bVar != null) {
            RectF rectF = w9bVar.c;
            if (tuh.e(8200) && tuh.e(131072)) {
                RectF rectF2 = nm.P;
                rectF2.set(f, f2, this.z + f, this.A + f2);
                float f3 = this.A / 2.0f;
                rectF.set(rectF2);
                rectF.inset(-nm.M(4.0f), -nm.M(4.0f));
                w9bVar.g(rectF);
                boolean d = w9bVar.d();
                w9bVar.a(canvas, so2.f(j(), so2.p(this.I, 255), so2.f(0.4f, this.L, so2.p(this.I, 255))));
                if (this.P) {
                    this.c0.rewind();
                    this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
                    canvas.save();
                    canvas.clipPath(this.c0);
                    w9bVar.a(canvas, this.J);
                    canvas.restore();
                }
                return d;
            }
            return false;
        }
        return false;
    }

    public final void g(Canvas canvas, RectF rectF, float f, Paint paint) {
        if (this.R) {
            RectF rectF2 = this.a0;
            if (rectF2.left != rectF.left || rectF2.top != rectF.top || rectF2.right != rectF.right || rectF2.bottom != rectF.bottom) {
                rectF2.set(rectF);
                bf9.h(rectF2, this.b0, this.c0);
            }
            canvas.drawPath(this.c0, paint);
            return;
        }
        canvas.drawRoundRect(rectF, f, f, paint);
    }

    public boolean h() {
        return true;
    }

    public int i() {
        if (this.R) {
            return 18;
        }
        return 3;
    }

    public float j() {
        return 0.0f;
    }

    public ImageReceiver k() {
        return null;
    }

    public xia l() {
        return null;
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public final void p(ArrayList arrayList) {
        this.T = arrayList;
        if (arrayList != null) {
            Collections.sort(arrayList, bf9.a0);
            if (this.S == null) {
                he0 he0Var = new he0(this.V, false);
                this.S = he0Var;
                he0Var.v = (short) 250;
                i63 i63Var = rc2.V;
                he0Var.s = nm.M(20.0f);
                this.S.p = nm.M(100.0f);
                he0 he0Var2 = this.S;
                he0Var2.o = this.A;
                he0Var2.h(nm.M(22.0f));
            }
            if (this.d0) {
                this.S.e();
            }
            for (int i = 0; i < arrayList.size() && i != 3; i++) {
                this.S.j(i, this.U, (TLObject) arrayList.get(i));
            }
            this.S.a(false, true);
        }
    }

    public final void q() {
        ImageReceiver imageReceiver;
        cn cnVar = this.C;
        if (cnVar == null || (imageReceiver = cnVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            ic9 x = imageReceiver.x();
            if (x != null) {
                x.D(true);
                return;
            }
            rn l = imageReceiver.l();
            if (l != null) {
                l.start();
            }
        }
    }

    public final void r() {
        ImageReceiver imageReceiver;
        cn cnVar = this.C;
        if (cnVar == null || (imageReceiver = cnVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            ic9 x = imageReceiver.x();
            if (x != null) {
                x.stop();
                return;
            }
            rn l = imageReceiver.l();
            if (l != null) {
                l.stop();
            }
        }
    }

    public void s(float f) {
        int i;
        this.M = so2.f(f, this.h, so2.f(j(), this.J, this.L));
        int f2 = so2.f(f, this.f, so2.f(j(), this.I, this.K));
        this.N = f2;
        int i2 = this.g;
        if (nm.B(f2) > 0.8f) {
            i = 0;
        } else {
            i = 1526726655;
        }
        this.O = so2.f(f, i2, i);
    }

    public void o() {
    }
}
