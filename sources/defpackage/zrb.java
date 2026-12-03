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
public abstract class zrb extends ksb {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override
    public final boolean B() {
        fsb fsbVar;
        qq9 qq9Var;
        CharSequence q;
        String str;
        if (this.u0 && (fsbVar = this.W) != null && ((ld2) fsbVar).getMessageObject() != null && (qq9Var = ((ld2) this.W).getMessageObject().y2) != null && !qq9Var.n.isEmpty() && (q = q()) != null && q.length() != 0) {
            try {
                str = qq9Var.v(this.u, this.v);
            } catch (Exception e) {
                ue4.g(e, true);
                str = null;
            }
            if (str != null && str.length() != 0) {
                ol.f(q, str);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void D(boolean z) {
        fsb fsbVar = this.W;
        if (fsbVar != null && ((ld2) fsbVar).B2() && !z) {
            ld2 ld2Var = (ld2) this.W;
            int e1 = ld2Var.getMessageObject().e1();
            SparseArray sparseArray = this.p0;
            Animator animator = (Animator) sparseArray.get(e1);
            if (animator != null) {
                animator.removeAllListeners();
                animator.cancel();
            }
            ld2Var.setSelectedBackgroundProgress(0.01f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
            ofFloat.addUpdateListener(new ay0(ld2Var, e1, (byte) 5));
            ofFloat.addListener(new ed2(ld2Var, (byte) 1));
            ofFloat.setDuration(300L);
            ofFloat.start();
            sparseArray.put(e1, ofFloat);
        }
    }

    @Override
    public final void K(fsb fsbVar, fsb fsbVar2) {
        boolean z;
        ld2 ld2Var = (ld2) fsbVar;
        ld2 ld2Var2 = (ld2) fsbVar2;
        if (ld2Var2 != null && (ld2Var2.getMessageObject() == null || ld2Var2.getMessageObject().e1() == ld2Var.getMessageObject().e1())) {
            z = false;
        } else {
            z = true;
        }
        this.w = ld2Var.getMessageObject().e1();
        try {
            int i = ld2Var.getMessageObject().k.edit_date;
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
        ofFloat.addUpdateListener(new a30((byte) 10, this, z));
        ofFloat.setDuration(250L);
        ofFloat.start();
        sparseArray.put(this.w, ofFloat);
        if (!z) {
            ld2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = lka.a;
        SharedPreferences.Editor edit = yg7.e1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(s87 s87Var) {
        try {
            int i = s87Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == s87Var.e1()) {
            e(true);
        }
    }

    public final void W(s87 s87Var, p87 p87Var, Canvas canvas) {
        s87 messageObject;
        fsb fsbVar = this.W;
        if (fsbVar != null && ((ld2) fsbVar).getMessageObject() != null && !this.q0 && !this.s0 && !this.u0 && (messageObject = ((ld2) this.W).getMessageObject()) != null && messageObject.B2 != null && s87Var.e1() == this.w) {
            int i = this.u;
            int i2 = p87Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, p87Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, p87Var.e.getText().length(), 0);
            if (j != j2) {
                boolean O3 = messageObject.O3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (O3) {
                    int i5 = wtb.Mc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = wtb.lg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (p87Var.J) {
                    i4 = ol.M(10.0f);
                } else if (p87Var.I) {
                    i4 = ol.M(0.0f);
                }
                g(canvas, p87Var.e, j, j2, true, true, i4);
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
            int i = wtb.Mc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = wtb.lg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
    }

    public final void Y(s87 s87Var, qq9 qq9Var, Canvas canvas) {
        isb isbVar;
        zrb zrbVar;
        Canvas canvas2;
        boolean z;
        if (this.u0 && qq9Var != null) {
            ArrayList arrayList = qq9Var.n;
            fsb fsbVar = this.W;
            if (fsbVar != null && ((ld2) fsbVar).getMessageObject() != null && ((ld2) this.W).getMessageObject().e1() == s87Var.e1()) {
                boolean O3 = s87Var.O3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (O3) {
                    int i = wtb.Mc;
                    paint2.setColor(s(i));
                    paint.setColor(s(i));
                } else {
                    int i2 = wtb.lg;
                    paint2.setColor(s(i2));
                    paint.setColor(s(i2));
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    Layout a = ((isb) arrayList.get(i3)).a();
                    if (a != null && a.getText() != null) {
                        int intValue = ((Integer) qq9Var.o.get(i3)).intValue();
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
                            canvas.translate(isbVar.getX(), isbVar.getY());
                            zrbVar = this;
                            canvas2 = canvas;
                            zrbVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                            canvas2.restore();
                            i3++;
                            this = zrbVar;
                            canvas = canvas2;
                        }
                    }
                    zrbVar = this;
                    canvas2 = canvas;
                    i3++;
                    this = zrbVar;
                    canvas = canvas2;
                }
            }
        }
    }

    public final void Z(ld2 ld2Var, int i, int i2) {
        boolean z;
        if (ld2Var == null) {
            return;
        }
        this.W = ld2Var;
        this.w = ld2Var.getMessageObject().e1();
        if (((ld2) this.W).getMessageObject().D == 36 && ((ld2) this.W).getMessageObject().y2 != null) {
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
        u6f u6fVar = this.D;
        if (u6fVar != null) {
            u6fVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        jsb jsbVar = this.C;
        if (jsbVar != null) {
            jsbVar.setVisibility(0);
        }
        S();
    }

    public final void a0(ld2 ld2Var) {
        ArrayList arrayList;
        qq9 qq9Var;
        this.X = ld2Var;
        s87 messageObject = ld2Var.getMessageObject();
        sd2 sd2Var = ld2Var.yb;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && ld2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, ld2Var.getDescriptionlayout().getWidth() + i, ld2Var.getDescriptionlayout().getHeight() + this.d);
        } else if (this.t0 && ld2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, ld2Var.getFactCheckLayout().getWidth() + i2, ld2Var.getFactCheckLayout().getHeight() + this.d);
        } else if (this.v0 && messageObject != null && (qq9Var = messageObject.y2) != null && !qq9Var.n.isEmpty()) {
            qq9 qq9Var2 = messageObject.y2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, qq9Var2.C + i3, qq9Var2.t() + i4);
        } else if (ld2Var.f2() && ld2Var.getCaptionLayout().f.size() > 0) {
            p87 p87Var = (p87) z00.g(1, ld2Var.getCaptionLayout().f);
            int i5 = this.c;
            rect.set(i5, this.d, p87Var.e.getWidth() + i5, (int) (p87Var.r(ld2Var.getCaptionLayout().f, sd2Var) + this.d + p87Var.f + p87Var.e.getHeight()));
        } else if (messageObject != null && (arrayList = messageObject.B2) != null && arrayList.size() > 0) {
            p87 p87Var2 = (p87) z00.g(1, messageObject.B2);
            int i6 = this.c;
            rect.set(i6, this.d, p87Var2.e.getWidth() + i6, (int) (p87Var2.r(messageObject.B2, sd2Var) + this.d + p87Var2.f + p87Var2.e.getHeight()));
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
    public final void h(int i, sk2 sk2Var, boolean z) {
        fsb fsbVar;
        int i2;
        int M;
        p87 p87Var;
        int i3;
        int i4;
        int M2;
        q87 captionLayout;
        int i5;
        int M3;
        p87 p87Var2;
        int i6;
        int i7;
        int M4;
        qq9 qq9Var;
        isb isbVar;
        if (z) {
            fsbVar = this.X;
        } else {
            fsbVar = this.W;
        }
        ld2 ld2Var = (ld2) fsbVar;
        if (ld2Var == null) {
            sk2Var.d = null;
            return;
        }
        s87 messageObject = ld2Var.getMessageObject();
        int i8 = 0;
        if (this.q0) {
            sk2Var.d = ld2Var.getDescriptionlayout();
            sk2Var.b = 0.0f;
            sk2Var.c = 0.0f;
            sk2Var.a = 0;
        } else if (this.s0) {
            sk2Var.d = ld2Var.getFactCheckLayout();
            sk2Var.b = 0.0f;
            sk2Var.c = 0.0f;
            sk2Var.a = 0;
        } else if (this.u0) {
            if (messageObject != null) {
                qq9Var = messageObject.y2;
            } else {
                qq9Var = null;
            }
            if (qq9Var != null) {
                ArrayList arrayList = qq9Var.o;
                ArrayList arrayList2 = qq9Var.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (i8 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList.get(i8)).intValue();
                            int length = ((isb) arrayList2.get(i8)).a().getText().length();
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
                    sk2Var.d = ((isb) arrayList2.get(i8)).a();
                    sk2Var.b = isbVar.getY();
                    sk2Var.c = isbVar.getX();
                    sk2Var.a = ((Integer) arrayList.get(i8)).intValue();
                    return;
                }
            }
            sk2Var.d = null;
        } else if (ld2Var.f2()) {
            ArrayList arrayList3 = ld2Var.getCaptionLayout().f;
            if (arrayList3.size() == 1) {
                sk2Var.d = ((p87) arrayList3.get(0)).e;
                sk2Var.b = p87Var2.f;
                p87 p87Var3 = (p87) arrayList3.get(0);
                if (p87Var3.J) {
                    i6 = ol.M(10.0f);
                } else {
                    i6 = 0;
                }
                if (p87Var3.n()) {
                    i7 = ((int) Math.ceil(captionLayout.e)) - i6;
                } else {
                    i7 = 0;
                }
                float f = -i7;
                sk2Var.c = f;
                if (p87Var3.I && !p87Var3.J) {
                    if (p87Var3.V) {
                        M4 = ol.M(14.0f);
                    } else {
                        M4 = ol.M(8.0f);
                    }
                    sk2Var.c = f + M4;
                }
                sk2Var.a = 0;
                return;
            }
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                p87 p87Var4 = (p87) arrayList3.get(i9);
                int i10 = i - p87Var4.n;
                if (i10 >= 0 && i10 <= p87Var4.e.getText().length()) {
                    sk2Var.d = p87Var4.e;
                    sk2Var.b = p87Var4.q(arrayList3) + p87Var4.f;
                    if (p87Var4.J) {
                        i5 = ol.M(10.0f);
                    } else {
                        i5 = 0;
                    }
                    if (p87Var4.n()) {
                        i8 = ((int) Math.ceil(captionLayout.e)) - i5;
                    }
                    float f2 = -i8;
                    sk2Var.c = f2;
                    if (p87Var4.I && !p87Var4.J) {
                        if (p87Var4.V) {
                            M3 = ol.M(14.0f);
                        } else {
                            M3 = ol.M(8.0f);
                        }
                        sk2Var.c = f2 + M3;
                    }
                    sk2Var.a = p87Var4.n;
                    return;
                }
            }
            sk2Var.d = null;
        } else {
            ArrayList arrayList4 = messageObject.B2;
            if (arrayList4 == null) {
                sk2Var.d = null;
            } else if (arrayList4.size() == 1) {
                sk2Var.d = ((p87) messageObject.B2.get(0)).e;
                sk2Var.b = p87Var.f;
                p87 p87Var5 = (p87) messageObject.B2.get(0);
                if (p87Var5.J) {
                    i3 = ol.M(10.0f);
                } else {
                    i3 = 0;
                }
                if (p87Var5.n()) {
                    i4 = ((int) Math.ceil(messageObject.x2)) - i3;
                } else {
                    i4 = 0;
                }
                float f3 = -i4;
                sk2Var.c = f3;
                if (p87Var5.I && !p87Var5.J) {
                    if (p87Var5.V) {
                        M2 = ol.M(14.0f);
                    } else {
                        M2 = ol.M(8.0f);
                    }
                    sk2Var.c = f3 + M2;
                }
                sk2Var.a = 0;
            } else {
                for (int i11 = 0; i11 < messageObject.B2.size(); i11++) {
                    p87 p87Var6 = (p87) messageObject.B2.get(i11);
                    int i12 = i - p87Var6.n;
                    if (i12 >= 0 && i12 <= p87Var6.e.getText().length()) {
                        sk2Var.d = p87Var6.e;
                        sk2Var.b = p87Var6.q(messageObject.B2) + p87Var6.f;
                        if (p87Var6.J) {
                            i2 = ol.M(10.0f);
                        } else {
                            i2 = 0;
                        }
                        if (p87Var6.n()) {
                            i8 = ((int) Math.ceil(messageObject.x2)) - i2;
                        }
                        float f4 = -i8;
                        sk2Var.c = f4;
                        if (p87Var6.I && !p87Var6.J) {
                            if (p87Var6.V) {
                                M = ol.M(14.0f);
                            } else {
                                M = ol.M(8.0f);
                            }
                            sk2Var.c = f4 + M;
                        }
                        sk2Var.a = p87Var6.n;
                        return;
                    }
                }
                sk2Var.d = null;
            }
        }
    }

    @Override
    public final int j(int r19, int r20, int r21, int r22, defpackage.fsb r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zrb.j(int, int, int, int, fsb, boolean):int");
    }

    @Override
    public final int l() {
        Layout layout;
        qq9 qq9Var;
        fsb fsbVar = this.W;
        if (fsbVar != null && ((ld2) fsbVar).getMessageObject() != null) {
            s87 messageObject = ((ld2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((ld2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((ld2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                if (messageObject != null) {
                    qq9Var = messageObject.y2;
                } else {
                    qq9Var = null;
                }
                if (qq9Var != null) {
                    ArrayList arrayList = qq9Var.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((isb) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((ld2) this.W).f2()) {
                layout = ((p87) ((ld2) this.W).getCaptionLayout().f.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.B2;
                if (arrayList2 != null) {
                    layout = ((p87) arrayList2.get(0)).e;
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
    public final java.lang.CharSequence r(defpackage.fsb r2, boolean r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zrb.r(fsb, boolean):java.lang.CharSequence");
    }

    @Override
    public void v() {
        super.v();
        fsb fsbVar = this.W;
        if (fsbVar != null && ((ld2) fsbVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        fsb fsbVar2 = this.W;
        if (fsbVar2 != null) {
            if (this.s0 || this.t0) {
                ((ld2) fsbVar2).r2();
            }
        }
    }
}
