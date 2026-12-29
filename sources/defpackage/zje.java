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
public abstract class zje extends kke {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override
    public final boolean B() {
        fke fkeVar;
        xu9 xu9Var;
        CharSequence q;
        String str;
        if (this.u0 && (fkeVar = this.W) != null && ((pd2) fkeVar).getMessageObject() != null && (xu9Var = ((pd2) this.W).getMessageObject().z2) != null && !xu9Var.n.isEmpty() && (q = q()) != null && q.length() != 0) {
            try {
                str = xu9Var.v(this.u, this.v);
            } catch (Exception e) {
                ug4.g(e, true);
                str = null;
            }
            if (str != null && str.length() != 0) {
                nm.f(q, str);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void D(boolean z) {
        fke fkeVar = this.W;
        if (fkeVar != null && ((pd2) fkeVar).N2() && !z) {
            pd2 pd2Var = (pd2) this.W;
            int j1 = pd2Var.getMessageObject().j1();
            SparseArray sparseArray = this.p0;
            Animator animator = (Animator) sparseArray.get(j1);
            if (animator != null) {
                animator.removeAllListeners();
                animator.cancel();
            }
            pd2Var.setSelectedBackgroundProgress(0.01f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
            ofFloat.addUpdateListener(new ty0(pd2Var, j1, (byte) 4));
            ofFloat.addListener(new bd2(pd2Var, (byte) 1));
            ofFloat.setDuration(300L);
            ofFloat.start();
            sparseArray.put(j1, ofFloat);
        }
    }

    @Override
    public final void K(fke fkeVar, fke fkeVar2) {
        boolean z;
        pd2 pd2Var = (pd2) fkeVar;
        pd2 pd2Var2 = (pd2) fkeVar2;
        if (pd2Var2 != null && (pd2Var2.getMessageObject() == null || pd2Var2.getMessageObject().j1() == pd2Var.getMessageObject().j1())) {
            z = false;
        } else {
            z = true;
        }
        this.w = pd2Var.getMessageObject().j1();
        try {
            int i = pd2Var.getMessageObject().k.edit_date;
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
        ofFloat.addUpdateListener(new e40(this, z, (byte) 10));
        ofFloat.setDuration(250L);
        ofFloat.start();
        sparseArray.put(this.w, ofFloat);
        if (!z) {
            pd2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = apa.a;
        SharedPreferences.Editor edit = mk7.g1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(dc7 dc7Var) {
        try {
            int i = dc7Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == dc7Var.j1()) {
            e(true);
        }
    }

    public final void W(dc7 dc7Var, zb7 zb7Var, Canvas canvas) {
        dc7 messageObject;
        fke fkeVar = this.W;
        if (fkeVar != null && ((pd2) fkeVar).getMessageObject() != null && !this.q0 && !this.s0 && !this.u0 && (messageObject = ((pd2) this.W).getMessageObject()) != null && messageObject.C2 != null && dc7Var.j1() == this.w) {
            int i = this.u;
            int i2 = zb7Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, zb7Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, zb7Var.e.getText().length(), 0);
            if (j != j2) {
                boolean c4 = messageObject.c4();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (c4) {
                    int i5 = yle.Gc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = yle.fg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (zb7Var.M) {
                    i4 = nm.M(10.0f);
                } else if (zb7Var.L) {
                    i4 = nm.M(0.0f);
                }
                g(canvas, zb7Var.e, j, j2, true, true, i4);
            }
        }
    }

    public final void X(dc7 dc7Var, zb7 zb7Var, Canvas canvas) {
        fke fkeVar;
        if (dc7Var != null && !this.q0 && !this.s0 && !this.u0 && (fkeVar = this.W) != null && ((pd2) fkeVar).getMessageObject() != null && ((pd2) this.W).getMessageObject().j1() == dc7Var.j1()) {
            int i = this.u;
            int i2 = zb7Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, zb7Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, zb7Var.e.getText().length(), 0);
            if (j != j2) {
                boolean c4 = dc7Var.c4();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (c4) {
                    int i5 = yle.Gc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = yle.fg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (zb7Var.M) {
                    i4 = nm.M(10.0f);
                } else if (zb7Var.L) {
                    i4 = nm.M(0.0f);
                }
                g(canvas, zb7Var.e, j, j2, true, true, i4);
            }
        }
    }

    public final void Y(boolean z, StaticLayout staticLayout, Canvas canvas) {
        if (!this.q0) {
            return;
        }
        Paint paint = this.p;
        Paint paint2 = this.o;
        if (z) {
            int i = yle.Gc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = yle.fg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
    }

    public final void Z(dc7 dc7Var, xu9 xu9Var, Canvas canvas) {
        ike ikeVar;
        zje zjeVar;
        Canvas canvas2;
        boolean z;
        if (this.u0 && xu9Var != null) {
            ArrayList arrayList = xu9Var.n;
            fke fkeVar = this.W;
            if (fkeVar != null && ((pd2) fkeVar).getMessageObject() != null && ((pd2) this.W).getMessageObject().j1() == dc7Var.j1()) {
                boolean c4 = dc7Var.c4();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (c4) {
                    int i = yle.Gc;
                    paint2.setColor(s(i));
                    paint.setColor(s(i));
                } else {
                    int i2 = yle.fg;
                    paint2.setColor(s(i2));
                    paint.setColor(s(i2));
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    Layout a = ((ike) arrayList.get(i3)).a();
                    if (a != null && a.getText() != null) {
                        int intValue = ((Integer) xu9Var.o.get(i3)).intValue();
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
                            canvas.translate(ikeVar.getX(), ikeVar.getY());
                            zjeVar = this;
                            canvas2 = canvas;
                            zjeVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                            canvas2.restore();
                            i3++;
                            this = zjeVar;
                            canvas = canvas2;
                        }
                    }
                    zjeVar = this;
                    canvas2 = canvas;
                    i3++;
                    this = zjeVar;
                    canvas = canvas2;
                }
            }
        }
    }

    public final void a0(pd2 pd2Var, int i, int i2) {
        boolean z;
        if (pd2Var == null) {
            return;
        }
        this.W = pd2Var;
        this.w = pd2Var.getMessageObject().j1();
        if (((pd2) this.W).getMessageObject().D == 36 && ((pd2) this.W).getMessageObject().z2 != null) {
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
        v3i v3iVar = this.D;
        if (v3iVar != null) {
            v3iVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        jke jkeVar = this.C;
        if (jkeVar != null) {
            jkeVar.setVisibility(0);
        }
        S();
    }

    public final void b0(pd2 pd2Var) {
        ArrayList arrayList;
        xu9 xu9Var;
        this.X = pd2Var;
        dc7 messageObject = pd2Var.getMessageObject();
        wd2 wd2Var = pd2Var.Vb;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && pd2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, pd2Var.getDescriptionlayout().getWidth() + i, pd2Var.getDescriptionlayout().getHeight() + this.d);
        } else if (this.t0 && pd2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, pd2Var.getFactCheckLayout().getWidth() + i2, pd2Var.getFactCheckLayout().getHeight() + this.d);
        } else if (this.v0 && messageObject != null && (xu9Var = messageObject.z2) != null && !xu9Var.n.isEmpty()) {
            xu9 xu9Var2 = messageObject.z2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, xu9Var2.C + i3, xu9Var2.t() + i4);
        } else if (pd2Var.o2() && pd2Var.getCaptionLayout().f.size() > 0) {
            zb7 zb7Var = (zb7) h50.g(1, pd2Var.getCaptionLayout().f);
            int i5 = this.c;
            rect.set(i5, this.d, zb7Var.e.getWidth() + i5, (int) (zb7Var.s(pd2Var.getCaptionLayout().f, wd2Var) + this.d + zb7Var.f + zb7Var.e.getHeight()));
        } else if (messageObject != null && (arrayList = messageObject.C2) != null && arrayList.size() > 0) {
            zb7 zb7Var2 = (zb7) h50.g(1, messageObject.C2);
            int i6 = this.c;
            rect.set(i6, this.d, zb7Var2.e.getWidth() + i6, (int) (zb7Var2.s(messageObject.C2, wd2Var) + this.d + zb7Var2.f + zb7Var2.e.getHeight()));
        } else {
            this.X = null;
        }
    }

    public final void c0(int i, int i2) {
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
    public final void h(int i, wk2 wk2Var, boolean z) {
        fke fkeVar;
        int i2;
        int M;
        zb7 zb7Var;
        int i3;
        int i4;
        int M2;
        ac7 captionLayout;
        int i5;
        int M3;
        zb7 zb7Var2;
        int i6;
        int i7;
        int M4;
        xu9 xu9Var;
        ike ikeVar;
        if (z) {
            fkeVar = this.X;
        } else {
            fkeVar = this.W;
        }
        pd2 pd2Var = (pd2) fkeVar;
        if (pd2Var == null) {
            wk2Var.d = null;
            return;
        }
        dc7 messageObject = pd2Var.getMessageObject();
        int i8 = 0;
        if (this.q0) {
            wk2Var.d = pd2Var.getDescriptionlayout();
            wk2Var.b = 0.0f;
            wk2Var.c = 0.0f;
            wk2Var.a = 0;
        } else if (this.s0) {
            wk2Var.d = pd2Var.getFactCheckLayout();
            wk2Var.b = 0.0f;
            wk2Var.c = 0.0f;
            wk2Var.a = 0;
        } else if (this.u0) {
            if (messageObject != null) {
                xu9Var = messageObject.z2;
            } else {
                xu9Var = null;
            }
            if (xu9Var != null) {
                ArrayList arrayList = xu9Var.o;
                ArrayList arrayList2 = xu9Var.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (i8 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList.get(i8)).intValue();
                            int length = ((ike) arrayList2.get(i8)).a().getText().length();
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
                    wk2Var.d = ((ike) arrayList2.get(i8)).a();
                    wk2Var.b = ikeVar.getY();
                    wk2Var.c = ikeVar.getX();
                    wk2Var.a = ((Integer) arrayList.get(i8)).intValue();
                    return;
                }
            }
            wk2Var.d = null;
        } else if (pd2Var.o2()) {
            ArrayList arrayList3 = pd2Var.getCaptionLayout().f;
            if (arrayList3.size() == 1) {
                wk2Var.d = ((zb7) arrayList3.get(0)).e;
                wk2Var.b = zb7Var2.f;
                zb7 zb7Var3 = (zb7) arrayList3.get(0);
                if (zb7Var3.M) {
                    i6 = nm.M(10.0f);
                } else {
                    i6 = 0;
                }
                if (zb7Var3.o()) {
                    i7 = ((int) Math.ceil(captionLayout.e)) - i6;
                } else {
                    i7 = 0;
                }
                float f = -i7;
                wk2Var.c = f;
                if (zb7Var3.L && !zb7Var3.M) {
                    if (zb7Var3.Y) {
                        M4 = nm.M(14.0f);
                    } else {
                        M4 = nm.M(8.0f);
                    }
                    wk2Var.c = f + M4;
                }
                wk2Var.a = 0;
                return;
            }
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                zb7 zb7Var4 = (zb7) arrayList3.get(i9);
                int i10 = i - zb7Var4.n;
                if (i10 >= 0 && i10 <= zb7Var4.e.getText().length()) {
                    wk2Var.d = zb7Var4.e;
                    wk2Var.b = zb7Var4.r(arrayList3) + zb7Var4.f;
                    if (zb7Var4.M) {
                        i5 = nm.M(10.0f);
                    } else {
                        i5 = 0;
                    }
                    if (zb7Var4.o()) {
                        i8 = ((int) Math.ceil(captionLayout.e)) - i5;
                    }
                    float f2 = -i8;
                    wk2Var.c = f2;
                    if (zb7Var4.L && !zb7Var4.M) {
                        if (zb7Var4.Y) {
                            M3 = nm.M(14.0f);
                        } else {
                            M3 = nm.M(8.0f);
                        }
                        wk2Var.c = f2 + M3;
                    }
                    wk2Var.a = zb7Var4.n;
                    return;
                }
            }
            wk2Var.d = null;
        } else {
            ArrayList arrayList4 = messageObject.C2;
            if (arrayList4 == null) {
                wk2Var.d = null;
            } else if (arrayList4.size() == 1) {
                wk2Var.d = ((zb7) messageObject.C2.get(0)).e;
                wk2Var.b = zb7Var.f;
                zb7 zb7Var5 = (zb7) messageObject.C2.get(0);
                if (zb7Var5.M) {
                    i3 = nm.M(10.0f);
                } else {
                    i3 = 0;
                }
                if (zb7Var5.o()) {
                    i4 = ((int) Math.ceil(messageObject.y2)) - i3;
                } else {
                    i4 = 0;
                }
                float f3 = -i4;
                wk2Var.c = f3;
                if (zb7Var5.L && !zb7Var5.M) {
                    if (zb7Var5.Y) {
                        M2 = nm.M(14.0f);
                    } else {
                        M2 = nm.M(8.0f);
                    }
                    wk2Var.c = f3 + M2;
                }
                wk2Var.a = 0;
            } else {
                for (int i11 = 0; i11 < messageObject.C2.size(); i11++) {
                    zb7 zb7Var6 = (zb7) messageObject.C2.get(i11);
                    int i12 = i - zb7Var6.n;
                    if (i12 >= 0 && i12 <= zb7Var6.e.getText().length()) {
                        wk2Var.d = zb7Var6.e;
                        wk2Var.b = zb7Var6.r(messageObject.C2) + zb7Var6.f;
                        if (zb7Var6.M) {
                            i2 = nm.M(10.0f);
                        } else {
                            i2 = 0;
                        }
                        if (zb7Var6.o()) {
                            i8 = ((int) Math.ceil(messageObject.y2)) - i2;
                        }
                        float f4 = -i8;
                        wk2Var.c = f4;
                        if (zb7Var6.L && !zb7Var6.M) {
                            if (zb7Var6.Y) {
                                M = nm.M(14.0f);
                            } else {
                                M = nm.M(8.0f);
                            }
                            wk2Var.c = f4 + M;
                        }
                        wk2Var.a = zb7Var6.n;
                        return;
                    }
                }
                wk2Var.d = null;
            }
        }
    }

    @Override
    public final int j(int r19, int r20, int r21, int r22, defpackage.fke r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zje.j(int, int, int, int, fke, boolean):int");
    }

    @Override
    public final int l() {
        Layout layout;
        xu9 xu9Var;
        fke fkeVar = this.W;
        if (fkeVar != null && ((pd2) fkeVar).getMessageObject() != null) {
            dc7 messageObject = ((pd2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((pd2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((pd2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                if (messageObject != null) {
                    xu9Var = messageObject.z2;
                } else {
                    xu9Var = null;
                }
                if (xu9Var != null) {
                    ArrayList arrayList = xu9Var.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((ike) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((pd2) this.W).o2()) {
                layout = ((zb7) ((pd2) this.W).getCaptionLayout().f.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.C2;
                if (arrayList2 != null) {
                    layout = ((zb7) arrayList2.get(0)).e;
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
    public final java.lang.CharSequence r(defpackage.fke r2, boolean r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zje.r(fke, boolean):java.lang.CharSequence");
    }

    @Override
    public void v() {
        super.v();
        fke fkeVar = this.W;
        if (fkeVar != null && ((pd2) fkeVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        fke fkeVar2 = this.W;
        if (fkeVar2 != null) {
            if (this.s0 || this.t0) {
                ((pd2) fkeVar2).B2();
            }
        }
    }
}
