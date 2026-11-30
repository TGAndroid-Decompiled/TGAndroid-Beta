package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class zpb extends kqb {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override
    public final boolean B() {
        fqb fqbVar;
        wo9 wo9Var;
        CharSequence q;
        String str;
        if (this.u0 && (fqbVar = this.W) != null && ((fc2) fqbVar).getMessageObject() != null && (wo9Var = ((fc2) this.W).getMessageObject().y2) != null && !wo9Var.n.isEmpty() && (q = q()) != null && q.length() != 0) {
            try {
                str = wo9Var.v(this.u, this.v);
            } catch (Exception e) {
                ed4.g(e, true);
                str = null;
            }
            if (str != null && str.length() != 0) {
                hl.f(q, str);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void D(boolean z) {
        fqb fqbVar = this.W;
        if (fqbVar != null && ((fc2) fqbVar).B2() && !z) {
            fc2 fc2Var = (fc2) this.W;
            int e1 = fc2Var.getMessageObject().e1();
            SparseArray sparseArray = this.p0;
            Animator animator = (Animator) sparseArray.get(e1);
            if (animator != null) {
                animator.removeAllListeners();
                animator.cancel();
            }
            fc2Var.setSelectedBackgroundProgress(0.01f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
            ofFloat.addUpdateListener(new dx0(fc2Var, e1, (byte) 5));
            ofFloat.addListener(new yb2(fc2Var, (byte) 1));
            ofFloat.setDuration(300L);
            ofFloat.start();
            sparseArray.put(e1, ofFloat);
        }
    }

    @Override
    public final void K(fqb fqbVar, fqb fqbVar2) {
        boolean z;
        fc2 fc2Var = (fc2) fqbVar;
        fc2 fc2Var2 = (fc2) fqbVar2;
        if (fc2Var2 != null && (fc2Var2.getMessageObject() == null || fc2Var2.getMessageObject().e1() == fc2Var.getMessageObject().e1())) {
            z = false;
        } else {
            z = true;
        }
        this.w = fc2Var.getMessageObject().e1();
        try {
            int i = fc2Var.getMessageObject().k.edit_date;
        } catch (Exception unused) {
        }
        this.U = 0.0f;
        this.q0 = this.r0;
        this.s0 = this.t0;
        this.u0 = this.v0;
        int i2 = this.w;
        SparseArray sparseArray = this.p0;
        Animator animator = (Animator) sparseArray.get(i2);
        if (animator != null) {
            animator.removeAllListeners();
            animator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new d20((byte) 10, this, z));
        ofFloat.setDuration(250L);
        ofFloat.start();
        sparseArray.put(this.w, ofFloat);
        if (!z) {
            fc2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = qia.a;
        SharedPreferences.Editor edit = ef7.e1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(a77 a77Var) {
        try {
            int i = a77Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == a77Var.e1()) {
            e(true);
        }
    }

    public final void W(a77 a77Var, x67 x67Var, Canvas canvas) {
        a77 messageObject;
        fqb fqbVar = this.W;
        if (fqbVar != null && ((fc2) fqbVar).getMessageObject() != null && !this.q0 && !this.s0 && !this.u0 && (messageObject = ((fc2) this.W).getMessageObject()) != null && messageObject.B2 != null && a77Var.e1() == this.w) {
            int i = this.u;
            int i2 = x67Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, x67Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, x67Var.e.getText().length(), 0);
            if (j != j2) {
                boolean O3 = messageObject.O3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (O3) {
                    int i5 = xrb.Mc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = xrb.lg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (x67Var.J) {
                    i4 = hl.M(10.0f);
                } else if (x67Var.I) {
                    i4 = hl.M(0.0f);
                }
                g(canvas, x67Var.e, j, j2, true, true, i4);
            }
        }
    }

    public final void X(boolean z, StaticLayout staticLayout, Canvas canvas) {
        if (!this.q0) {
            return;
        }
        Paint paint = this.p;
        Paint paint2 = this.o;
        if (z) {
            int i = xrb.Mc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = xrb.lg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
    }

    public final void Y(a77 a77Var, wo9 wo9Var, Canvas canvas) {
        iqb iqbVar;
        zpb zpbVar;
        Canvas canvas2;
        boolean z;
        if (this.u0 && wo9Var != null) {
            ArrayList arrayList = wo9Var.n;
            fqb fqbVar = this.W;
            if (fqbVar != null && ((fc2) fqbVar).getMessageObject() != null && ((fc2) this.W).getMessageObject().e1() == a77Var.e1()) {
                boolean O3 = a77Var.O3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (O3) {
                    int i = xrb.Mc;
                    paint2.setColor(s(i));
                    paint.setColor(s(i));
                } else {
                    int i2 = xrb.lg;
                    paint2.setColor(s(i2));
                    paint.setColor(s(i2));
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    Layout a = ((iqb) arrayList.get(i3)).a();
                    if (a != null && a.getText() != null) {
                        int intValue = ((Integer) wo9Var.o.get(i3)).intValue();
                        int length = a.getText().length();
                        int j = Utilities.j(this.u - intValue, length, 0);
                        int j2 = Utilities.j(this.v - intValue, length, 0);
                        if (j != j2) {
                            boolean z2 = true;
                            if (this.u >= intValue) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (this.v > intValue + length) {
                                z2 = false;
                            }
                            canvas.save();
                            canvas.translate(iqbVar.getX(), iqbVar.getY());
                            zpbVar = this;
                            canvas2 = canvas;
                            zpbVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                            canvas2.restore();
                            i3++;
                            this = zpbVar;
                            canvas = canvas2;
                        }
                    }
                    zpbVar = this;
                    canvas2 = canvas;
                    i3++;
                    this = zpbVar;
                    canvas = canvas2;
                }
            }
        }
    }

    public final void Z(fc2 fc2Var, int i, int i2) {
        boolean z;
        if (fc2Var == null) {
            return;
        }
        this.W = fc2Var;
        this.w = fc2Var.getMessageObject().e1();
        if (((fc2) this.W).getMessageObject().D == 36 && ((fc2) this.W).getMessageObject().y2 != null) {
            z = true;
        } else {
            z = false;
        }
        this.u0 = z;
        if (z) {
            this.q0 = false;
            this.s0 = false;
        }
        this.u = i;
        this.v = i2;
        v();
        s4f s4fVar = this.D;
        if (s4fVar != null) {
            s4fVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        jqb jqbVar = this.C;
        if (jqbVar != null) {
            jqbVar.setVisibility(0);
        }
        S();
    }

    public final void a0(fc2 fc2Var) {
        ArrayList arrayList;
        wo9 wo9Var;
        this.X = fc2Var;
        a77 messageObject = fc2Var.getMessageObject();
        mc2 mc2Var = fc2Var.vb;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && fc2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, fc2Var.getDescriptionlayout().getWidth() + i, fc2Var.getDescriptionlayout().getHeight() + this.d);
        } else if (this.t0 && fc2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, fc2Var.getFactCheckLayout().getWidth() + i2, fc2Var.getFactCheckLayout().getHeight() + this.d);
        } else if (this.v0 && messageObject != null && (wo9Var = messageObject.y2) != null && !wo9Var.n.isEmpty()) {
            wo9 wo9Var2 = messageObject.y2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, wo9Var2.C + i3, wo9Var2.t() + i4);
        } else if (fc2Var.f2() && fc2Var.getCaptionLayout().e.size() > 0) {
            x67 x67Var = (x67) b00.g(1, fc2Var.getCaptionLayout().e);
            int i5 = this.c;
            rect.set(i5, this.d, x67Var.e.getWidth() + i5, (int) (x67Var.r(fc2Var.getCaptionLayout().e, mc2Var) + this.d + x67Var.f + x67Var.e.getHeight()));
        } else if (messageObject != null && (arrayList = messageObject.B2) != null && arrayList.size() > 0) {
            x67 x67Var2 = (x67) b00.g(1, messageObject.B2);
            int i6 = this.c;
            rect.set(i6, this.d, x67Var2.e.getWidth() + i6, (int) (x67Var2.r(messageObject.B2, mc2Var) + this.d + x67Var2.f + x67Var2.e.getHeight()));
        } else {
            this.X = null;
        }
    }

    public final void b0(int i, int i2) {
        if (this.a == i && this.b == i2) {
            return;
        }
        this.a = i;
        this.b = i2;
        v();
    }

    @Override
    public final void e(boolean z) {
        super.e(z);
        this.q0 = false;
        this.s0 = false;
        this.u0 = false;
    }

    @Override
    public final void h(int i, mj2 mj2Var, boolean z) {
        fqb fqbVar;
        int i2;
        int M;
        x67 x67Var;
        int i3;
        int i4;
        int M2;
        int i5;
        int M3;
        x67 x67Var2;
        int i6;
        int i7;
        int M4;
        wo9 wo9Var;
        iqb iqbVar;
        if (z) {
            fqbVar = this.X;
        } else {
            fqbVar = this.W;
        }
        fc2 fc2Var = (fc2) fqbVar;
        if (fc2Var == null) {
            mj2Var.d = null;
            return;
        }
        a77 messageObject = fc2Var.getMessageObject();
        int i8 = 0;
        if (this.q0) {
            mj2Var.d = fc2Var.getDescriptionlayout();
            mj2Var.b = 0.0f;
            mj2Var.c = 0.0f;
            mj2Var.a = 0;
        } else if (this.s0) {
            mj2Var.d = fc2Var.getFactCheckLayout();
            mj2Var.b = 0.0f;
            mj2Var.c = 0.0f;
            mj2Var.a = 0;
        } else if (this.u0) {
            if (messageObject != null) {
                wo9Var = messageObject.y2;
            } else {
                wo9Var = null;
            }
            if (wo9Var != null) {
                ArrayList arrayList = wo9Var.o;
                ArrayList arrayList2 = wo9Var.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (i8 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList.get(i8)).intValue();
                            int length = ((iqb) arrayList2.get(i8)).a().getText().length();
                            if (i >= intValue && i <= intValue + length) {
                                break;
                            }
                            i8++;
                        } else {
                            i8 = -1;
                            break;
                        }
                    }
                    if (i8 < 0) {
                        i8 = arrayList2.size() - 1;
                    }
                    mj2Var.d = ((iqb) arrayList2.get(i8)).a();
                    mj2Var.b = iqbVar.getY();
                    mj2Var.c = iqbVar.getX();
                    mj2Var.a = ((Integer) arrayList.get(i8)).intValue();
                    return;
                }
            }
            mj2Var.d = null;
        } else if (fc2Var.f2()) {
            y67 captionLayout = fc2Var.getCaptionLayout();
            ArrayList arrayList3 = captionLayout.e;
            float f = captionLayout.d;
            if (arrayList3.size() == 1) {
                mj2Var.d = ((x67) arrayList3.get(0)).e;
                mj2Var.b = x67Var2.f;
                x67 x67Var3 = (x67) arrayList3.get(0);
                if (x67Var3.J) {
                    i6 = hl.M(10.0f);
                } else {
                    i6 = 0;
                }
                if (x67Var3.n()) {
                    i7 = ((int) Math.ceil(f)) - i6;
                } else {
                    i7 = 0;
                }
                float f2 = -i7;
                mj2Var.c = f2;
                if (x67Var3.I && !x67Var3.J) {
                    if (x67Var3.V) {
                        M4 = hl.M(14.0f);
                    } else {
                        M4 = hl.M(8.0f);
                    }
                    mj2Var.c = f2 + M4;
                }
                mj2Var.a = 0;
                return;
            }
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                x67 x67Var4 = (x67) arrayList3.get(i9);
                int i10 = i - x67Var4.n;
                if (i10 >= 0 && i10 <= x67Var4.e.getText().length()) {
                    mj2Var.d = x67Var4.e;
                    mj2Var.b = x67Var4.q(arrayList3) + x67Var4.f;
                    if (x67Var4.J) {
                        i5 = hl.M(10.0f);
                    } else {
                        i5 = 0;
                    }
                    if (x67Var4.n()) {
                        i8 = ((int) Math.ceil(f)) - i5;
                    }
                    float f3 = -i8;
                    mj2Var.c = f3;
                    if (x67Var4.I && !x67Var4.J) {
                        if (x67Var4.V) {
                            M3 = hl.M(14.0f);
                        } else {
                            M3 = hl.M(8.0f);
                        }
                        mj2Var.c = f3 + M3;
                    }
                    mj2Var.a = x67Var4.n;
                    return;
                }
            }
            mj2Var.d = null;
        } else {
            ArrayList arrayList4 = messageObject.B2;
            if (arrayList4 == null) {
                mj2Var.d = null;
            } else if (arrayList4.size() == 1) {
                mj2Var.d = ((x67) messageObject.B2.get(0)).e;
                mj2Var.b = x67Var.f;
                x67 x67Var5 = (x67) messageObject.B2.get(0);
                if (x67Var5.J) {
                    i3 = hl.M(10.0f);
                } else {
                    i3 = 0;
                }
                if (x67Var5.n()) {
                    i4 = ((int) Math.ceil(messageObject.x2)) - i3;
                } else {
                    i4 = 0;
                }
                float f4 = -i4;
                mj2Var.c = f4;
                if (x67Var5.I && !x67Var5.J) {
                    if (x67Var5.V) {
                        M2 = hl.M(14.0f);
                    } else {
                        M2 = hl.M(8.0f);
                    }
                    mj2Var.c = f4 + M2;
                }
                mj2Var.a = 0;
            } else {
                for (int i11 = 0; i11 < messageObject.B2.size(); i11++) {
                    x67 x67Var6 = (x67) messageObject.B2.get(i11);
                    int i12 = i - x67Var6.n;
                    if (i12 >= 0 && i12 <= x67Var6.e.getText().length()) {
                        mj2Var.d = x67Var6.e;
                        mj2Var.b = x67Var6.q(messageObject.B2) + x67Var6.f;
                        if (x67Var6.J) {
                            i2 = hl.M(10.0f);
                        } else {
                            i2 = 0;
                        }
                        if (x67Var6.n()) {
                            i8 = ((int) Math.ceil(messageObject.x2)) - i2;
                        }
                        float f5 = -i8;
                        mj2Var.c = f5;
                        if (x67Var6.I && !x67Var6.J) {
                            if (x67Var6.V) {
                                M = hl.M(14.0f);
                            } else {
                                M = hl.M(8.0f);
                            }
                            mj2Var.c = f5 + M;
                        }
                        mj2Var.a = x67Var6.n;
                        return;
                    }
                }
                mj2Var.d = null;
            }
        }
    }

    @Override
    public final int j(int r19, int r20, int r21, int r22, defpackage.fqb r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zpb.j(int, int, int, int, fqb, boolean):int");
    }

    @Override
    public final int l() {
        Layout layout;
        wo9 wo9Var;
        fqb fqbVar = this.W;
        if (fqbVar != null && ((fc2) fqbVar).getMessageObject() != null) {
            a77 messageObject = ((fc2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((fc2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((fc2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                if (messageObject != null) {
                    wo9Var = messageObject.y2;
                } else {
                    wo9Var = null;
                }
                if (wo9Var != null) {
                    ArrayList arrayList = wo9Var.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((iqb) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((fc2) this.W).f2()) {
                layout = ((x67) ((fc2) this.W).getCaptionLayout().e.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.B2;
                if (arrayList2 != null) {
                    layout = ((x67) arrayList2.get(0)).e;
                }
                layout = null;
            }
            if (layout != null) {
                return layout.getLineBottom(0) - layout.getLineTop(0);
            }
        }
        return 0;
    }

    @Override
    public final java.lang.CharSequence r(defpackage.fqb r2, boolean r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zpb.r(fqb, boolean):java.lang.CharSequence");
    }

    @Override
    public void v() {
        super.v();
        fqb fqbVar = this.W;
        if (fqbVar != null && ((fc2) fqbVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        fqb fqbVar2 = this.W;
        if (fqbVar2 != null) {
            if (this.s0 || this.t0) {
                ((fc2) fqbVar2).r2();
            }
        }
    }
}
