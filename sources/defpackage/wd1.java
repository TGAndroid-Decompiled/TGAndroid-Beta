package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;
public final class wd1 {
    public final vd1 a;
    public final uhb b;
    public xd1 c;
    public Runnable d;
    public rd1 e;
    public be1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final o1 j = new o1(this, (byte) 15);

    public wd1(File file, vd1 vd1Var) {
        this.a = vd1Var;
        this.b = new uhb(file, vd1Var.F0(), vd1Var.o0(), new nt0(this, (byte) 24));
    }

    public static void e(View view, float[] fArr) {
        while (view != null) {
            view.getMatrix().mapPoints(fArr);
            fArr[0] = fArr[0] + view.getLeft();
            fArr[1] = fArr[1] + view.getTop();
            if (view.getParent() instanceof View) {
                view = (View) view.getParent();
                fArr[0] = fArr[0] - view.getScrollX();
                fArr[1] = fArr[1] - view.getScrollY();
            } else {
                return;
            }
        }
    }

    public static void g(be1 be1Var, float[] fArr) {
        float extendedPaddingTop;
        by3 editText = be1Var.getEditText();
        Layout layout = editText.getLayout();
        if (layout != null && layout.getLineCount() > 0) {
            extendedPaddingTop = editText.getBaseline() - layout.getLineBaseline(0);
        } else {
            extendedPaddingTop = editText.getExtendedPaddingTop();
        }
        fArr[0] = ((editText.getCompoundPaddingLeft() + editText.getLeft()) - editText.getScrollX()) - (be1Var.getWidth() / 2.0f);
        fArr[1] = (editText.getTop() + extendedPaddingTop) - (be1Var.getHeight() / 2.0f);
        fArr[2] = (editText.getWidth() - editText.getCompoundPaddingLeft()) - editText.getCompoundPaddingRight();
    }

    public final void a() {
        String s;
        if (!c()) {
            return;
        }
        vd1 vd1Var = this.a;
        be1 y = vd1Var.y();
        y.setLoading(true);
        uhb uhbVar = this.b;
        Objects.requireNonNull(uhbVar);
        y.setPendingProvider(new md1(uhbVar, (byte) 1));
        vd1Var.J0(y);
        uhbVar.A();
        uhbVar.y = new td1(vd1Var, (byte) 0);
        uhbVar.w(new ud1(new TextPaint(y.getEditText().getPaint()), (byte) 0), y.getLineWidth() * 0.96f, 1);
        xd1 xd1Var = this.c;
        if (xd1Var != null) {
            xd1Var.b();
            this.c = null;
        }
        Context context = y.getContext();
        FrameLayout o = vd1Var.o();
        ule x = vd1Var.x();
        cl2 cl2Var = uhbVar.f;
        if (cl2Var == null) {
            s = "";
        } else {
            s = nq3.s(cl2Var.o());
        }
        xd1 xd1Var2 = new xd1(context, o, x, s, new a21(this, y, (byte) 18));
        this.c = xd1Var2;
        this.b.z(vd1Var.F0(), vd1Var.o0(), new d57(this, xd1Var2, y, (byte) 15));
    }

    public final void b(be1 be1Var) {
        vd1 vd1Var = this.a;
        be1Var.setPositionProvider(new td1(vd1Var, (byte) 1));
        be1Var.setOnEditing(new x0(this, be1Var, (byte) 14));
        be1Var.setOnSeek(new ng2(vd1Var, (byte) 12));
        be1Var.setRangeProvider(new j75(this, (byte) 17));
    }

    public final boolean c() {
        if (this.b.f != null && this.a.I() == null) {
            return true;
        }
        return false;
    }

    public final float d(be1 be1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(be1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(be1 be1Var) {
        rd1 rd1Var = this.e;
        o1 o1Var = this.j;
        if (rd1Var != null) {
            rd1Var.b();
            this.e.removeCallbacks(o1Var);
        }
        this.f = be1Var;
        rd1 rd1Var2 = this.e;
        if (be1Var == null) {
            if (rd1Var2 != null) {
                rd1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        if (rd1Var2 == null) {
            rd1 rd1Var3 = new rd1(be1Var.getContext());
            this.e = rd1Var3;
            rd1Var3.setOnClick(new ubf(this) {
                public final wd1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    qhb qhbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    wd1 wd1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            be1 be1Var2 = wd1Var.f;
                            if (be1Var2 != null && wd1Var.e != null && be1Var2.x(intValue) != null) {
                                wd1Var.e.b();
                                String charSequence2 = be1Var2.getText().toString();
                                wd1Var.i = be1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                wd1.g(be1Var2, fArr);
                                String str = null;
                                if (be1Var2.J0) {
                                    qhbVar = be1Var2.w(intValue);
                                } else {
                                    qhbVar = null;
                                }
                                if (qhbVar != null) {
                                    be1Var2.H0 = qhbVar;
                                    be1Var2.K0 = true;
                                    CharSequence charSequence3 = qhbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    be1Var2.setText(charSequence3);
                                    be1Var2.K0 = false;
                                    be1Var2.getEditText().setSelection(be1Var2.getEditText().length());
                                    ubf ubfVar = be1Var2.P0;
                                    if (ubfVar != null) {
                                        ae1 ae1Var = be1Var2.R0;
                                        long j = qhbVar.a;
                                        if (ae1Var != null) {
                                            j = Math.max(j, ((wd1) ((j75) ae1Var).b).a.F0());
                                        }
                                        ubfVar.a(Long.valueOf(j));
                                    }
                                    rd1 rd1Var4 = wd1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = be1Var2.x(-1);
                                    CharSequence x2 = be1Var2.x(1);
                                    rd1Var4.b();
                                    rd1Var4.N = f;
                                    rd1Var4.O = f2;
                                    rd1Var4.P = f3;
                                    qd1[] qd1VarArr = rd1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    qd1 qd1Var = qd1VarArr[c];
                                    for (qd1 qd1Var2 : qd1VarArr) {
                                        mie mieVar = qd1Var2.h;
                                        qd1Var2.i = mieVar;
                                        if (mieVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        qd1Var2.k = z;
                                        qd1Var2.j = qd1Var2.e.c;
                                    }
                                    rd1Var4.V = qd1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    rd1Var4.W = str2;
                                    qd1 qd1Var3 = qd1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    qd1Var3.b(charSequence);
                                    qd1 qd1Var4 = qd1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    qd1Var4.b(str);
                                    rd1Var4.U = qd1Var;
                                    rd1Var4.T = SystemClock.elapsedRealtime();
                                    rd1Var4.invalidate();
                                    be1Var2.getEditText().setAlpha(0.0f);
                                    be1Var2.setSelectionWidth(wd1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            be1 be1Var3 = wd1Var.f;
                            if (be1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    be1Var3.getEditText().setAlpha(1.0f);
                                    be1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                be1Var3.setSelectionWidth(nm.V1(wd1Var.i, be1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.e.setOnSwitchProgress(new ubf(this) {
                public final wd1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    qhb qhbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    wd1 wd1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            be1 be1Var2 = wd1Var.f;
                            if (be1Var2 != null && wd1Var.e != null && be1Var2.x(intValue) != null) {
                                wd1Var.e.b();
                                String charSequence2 = be1Var2.getText().toString();
                                wd1Var.i = be1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                wd1.g(be1Var2, fArr);
                                String str = null;
                                if (be1Var2.J0) {
                                    qhbVar = be1Var2.w(intValue);
                                } else {
                                    qhbVar = null;
                                }
                                if (qhbVar != null) {
                                    be1Var2.H0 = qhbVar;
                                    be1Var2.K0 = true;
                                    CharSequence charSequence3 = qhbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    be1Var2.setText(charSequence3);
                                    be1Var2.K0 = false;
                                    be1Var2.getEditText().setSelection(be1Var2.getEditText().length());
                                    ubf ubfVar = be1Var2.P0;
                                    if (ubfVar != null) {
                                        ae1 ae1Var = be1Var2.R0;
                                        long j = qhbVar.a;
                                        if (ae1Var != null) {
                                            j = Math.max(j, ((wd1) ((j75) ae1Var).b).a.F0());
                                        }
                                        ubfVar.a(Long.valueOf(j));
                                    }
                                    rd1 rd1Var4 = wd1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = be1Var2.x(-1);
                                    CharSequence x2 = be1Var2.x(1);
                                    rd1Var4.b();
                                    rd1Var4.N = f;
                                    rd1Var4.O = f2;
                                    rd1Var4.P = f3;
                                    qd1[] qd1VarArr = rd1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    qd1 qd1Var = qd1VarArr[c];
                                    for (qd1 qd1Var2 : qd1VarArr) {
                                        mie mieVar = qd1Var2.h;
                                        qd1Var2.i = mieVar;
                                        if (mieVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        qd1Var2.k = z;
                                        qd1Var2.j = qd1Var2.e.c;
                                    }
                                    rd1Var4.V = qd1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    rd1Var4.W = str2;
                                    qd1 qd1Var3 = qd1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    qd1Var3.b(charSequence);
                                    qd1 qd1Var4 = qd1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    qd1Var4.b(str);
                                    rd1Var4.U = qd1Var;
                                    rd1Var4.T = SystemClock.elapsedRealtime();
                                    rd1Var4.invalidate();
                                    be1Var2.getEditText().setAlpha(0.0f);
                                    be1Var2.setSelectionWidth(wd1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            be1 be1Var3 = wd1Var.f;
                            if (be1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    be1Var3.getEditText().setAlpha(1.0f);
                                    be1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                be1Var3.setSelectionWidth(nm.V1(wd1Var.i, be1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.a.i0().addView(this.e, euh.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        o1Var.run();
    }
}
