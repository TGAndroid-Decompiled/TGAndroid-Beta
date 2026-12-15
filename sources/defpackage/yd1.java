package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class yd1 extends pvb {
    public final ArrayList D0;
    public ihb E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public wd1 J0;
    public vd1 K0;
    public qmc L0;
    public qmc M0;
    public final p1 N0;
    public xd1 O0;
    public float P0;

    public yd1(Context context, PointF pointF, int i, cqb cqbVar) {
        super(context, pointF, i, "", cqbVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 15);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new d7(this, (byte) 4));
    }

    public static void v(kx3 kx3Var, int i) {
        if (i == 3) {
            float textSize = kx3Var.getTextSize();
            kx3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, Integer.MIN_VALUE);
            return;
        }
        kx3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<ihb> getSegments() {
        return this.D0;
    }

    @Override
    public float getSelectionWidth() {
        float f = this.P0;
        if (f >= 0.0f) {
            return f;
        }
        return super.getSelectionWidth();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p1 p1Var = this.N0;
        removeCallbacks(p1Var);
        postOnAnimation(p1Var);
    }

    @Override
    public final void onDetachedFromWindow() {
        removeCallbacks(this.N0);
        super.onDetachedFromWindow();
    }

    @Override
    public final void q() {
        if (!this.G0) {
            this.G0 = true;
            getEditText().setSpokenWords(null);
            qmc qmcVar = this.L0;
            if (qmcVar != null) {
                qmcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            qmc qmcVar = this.L0;
            if (qmcVar != null) {
                qmcVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override
    public void setBaseFontSize(int i) {
        super.setBaseFontSize(i);
        v(getEditText(), getType());
    }

    public void setLoading(boolean z) {
        if (this.F0 == z) {
            return;
        }
        this.F0 = z;
        t();
    }

    @Override
    public void setMaxWidth(int i) {
        this.I0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(qmc qmcVar) {
        this.L0 = qmcVar;
    }

    public void setOnSeek(qmc qmcVar) {
        this.M0 = qmcVar;
    }

    public void setPendingProvider(vd1 vd1Var) {
        this.K0 = vd1Var;
    }

    public void setPositionProvider(wd1 wd1Var) {
        this.J0 = wd1Var;
    }

    public void setRangeProvider(xd1 xd1Var) {
        this.O0 = xd1Var;
    }

    public void setSegments(ArrayList<ihb> arrayList) {
        ArrayList<ihb> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        ihb ihbVar = this.E0;
        if (ihbVar != null && !arrayList2.contains(ihbVar) && !this.G0) {
            this.E0 = null;
        }
        z();
    }

    public void setSelectionWidth(float f) {
        if (this.P0 == f) {
            return;
        }
        this.P0 = f;
        m();
    }

    @Override
    public final void t() {
        kx3 editText = getEditText();
        if (editText == null) {
            return;
        }
        if (this.F0 && editText.getText().length() <= 0) {
            editText.setHint("…");
            editText.setHintTextColor(-1711276033);
            return;
        }
        editText.setHint((CharSequence) null);
    }

    public final void u(long j, long j2, String str, int[] iArr) {
        ?? obj = new Object();
        obj.a = j;
        obj.b = j2;
        obj.c = str;
        obj.d = iArr;
        obj.e = true;
        this.D0.add(obj);
    }

    public final ihb w(int i) {
        int indexOf;
        int i2;
        ihb ihbVar = this.E0;
        ArrayList arrayList = this.D0;
        if (ihbVar == null) {
            indexOf = -1;
        } else {
            indexOf = arrayList.indexOf(ihbVar);
        }
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            ihb ihbVar2 = (ihb) arrayList.get(i2);
            xd1 xd1Var = this.O0;
            if (xd1Var != null) {
                long T = ((td1) ((rjd) xd1Var).a).a.T();
                long K = ((td1) ((rjd) this.O0).a).a.K();
                if (ihbVar2.b > T) {
                    if (K > T && ihbVar2.a >= K) {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            return ihbVar2;
        }
        return null;
    }

    public final CharSequence x(int i) {
        ihb ihbVar;
        if (this.G0) {
            ihbVar = w(i);
        } else {
            ihbVar = null;
        }
        if (ihbVar == null) {
            return null;
        }
        CharSequence charSequence = ihbVar.c;
        if (charSequence == null) {
            return "";
        }
        return charSequence;
    }

    public final void y(int i, int i2, ArrayList arrayList) {
        Typeface typeface;
        String charSequence;
        float f;
        float f2;
        float f3;
        int i3;
        int[] iArr;
        yd1 yd1Var = this;
        int i4 = i;
        ArrayList arrayList2 = yd1Var.D0;
        if (!arrayList2.isEmpty() && i4 > 0 && i2 > 0) {
            kx3 kx3Var = new kx3(yd1Var.getContext());
            kx3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            int i5 = 0;
            kx3Var.setBackgroundColor(0);
            kx3Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
            if (yd1Var.getTypeface() != null) {
                typeface = yd1Var.getTypeface().b();
            } else {
                typeface = null;
            }
            if (typeface != null) {
                kx3Var.setTypeface(typeface);
            }
            kx3Var.setTextSize(0, yd1Var.getTextSize());
            kx3Var.setBreakStrategy(0);
            if (yd1Var.getType() != 3) {
                kx3Var.setFrameColor(-16777216);
            }
            kx3Var.setHorizontallyScrolling(false);
            kx3Var.setMaxLines(3);
            int i6 = yd1Var.I0;
            if (i6 > 0) {
                kx3Var.setMaxWidth(i6);
            }
            float f4 = 2.0f;
            float width = (yd1Var.getWidth() / 2.0f) + yd1Var.getX();
            float height = (yd1Var.getHeight() / 2.0f) + yd1Var.getY();
            float scaleX = yd1Var.getScaleX();
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                ihb ihbVar = (ihb) arrayList2.get(i7);
                CharSequence charSequence2 = ihbVar.c;
                if (charSequence2 == null) {
                    charSequence = "";
                } else {
                    charSequence = charSequence2.toString();
                }
                if (!charSequence.trim().isEmpty()) {
                    f = width;
                    if (ihbVar.b > ihbVar.a) {
                        kx3Var.setText(charSequence);
                        int i8 = yd1Var.I0;
                        if (i8 > 0) {
                            i3 = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
                        } else {
                            i3 = i5;
                        }
                        kx3Var.measure(i3, i5);
                        int measuredWidth = kx3Var.getMeasuredWidth() + 1;
                        int measuredHeight = kx3Var.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            ooc oocVar = new ooc();
                            oocVar.a = (byte) 11;
                            f2 = f4;
                            f3 = height;
                            oocVar.V = ihbVar.a;
                            oocVar.W = ihbVar.b;
                            int[] iArr2 = ihbVar.d;
                            if (iArr2 == null) {
                                iArr = null;
                            } else {
                                iArr = (int[]) iArr2.clone();
                            }
                            oocVar.X = iArr;
                            oocVar.j = charSequence;
                            oocVar.b = (byte) yd1Var.getType();
                            oocVar.l = yd1Var.getSwatch().a;
                            oocVar.m = yd1Var.getTextSize();
                            oocVar.n = yd1Var.getTypeface();
                            oocVar.p = yd1Var.getAlign();
                            oocVar.q = measuredWidth;
                            oocVar.r = measuredHeight;
                            float f5 = measuredWidth;
                            float f6 = f5 * scaleX;
                            float f7 = i4;
                            oocVar.f = f6 / f7;
                            float f8 = measuredHeight;
                            float f9 = f8 * scaleX;
                            float f10 = i2;
                            oocVar.g = f9 / f10;
                            oocVar.c = (f - (f6 / f2)) / f7;
                            oocVar.d = (f3 - (f9 / f2)) / f10;
                            oocVar.e = (float) ((-yd1Var.getRotation()) * 0.017453292519943295d);
                            oocVar.y = f / f7;
                            oocVar.z = f3 / f10;
                            oocVar.w = f5 / f7;
                            oocVar.x = f8 / f10;
                            oocVar.v = scaleX;
                            arrayList.add(oocVar);
                            i7++;
                            yd1Var = this;
                            i4 = i;
                            f4 = f2;
                            width = f;
                            height = f3;
                            i5 = 0;
                        }
                    }
                } else {
                    f = width;
                }
                f2 = f4;
                f3 = height;
                i7++;
                yd1Var = this;
                i4 = i;
                f4 = f2;
                width = f;
                height = f3;
                i5 = 0;
            }
        }
    }

    public final void z() {
        wd1 wd1Var;
        int[] iArr;
        ihb ihbVar;
        boolean z;
        if (!this.G0 && (wd1Var = this.J0) != null && !this.s) {
            long j = wd1Var.get();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.D0;
                iArr = null;
                if (i < arrayList.size()) {
                    ihbVar = (ihb) arrayList.get(i);
                    if (j >= ihbVar.a && j < ihbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    ihbVar = null;
                    break;
                }
            }
            vd1 vd1Var = this.K0;
            if (vd1Var != null) {
                if (ihbVar == null) {
                    lhb lhbVar = (lhb) ((mh0) vd1Var).b;
                    if (lhbVar.o && !lhbVar.h && !lhbVar.e(lhb.a(j))) {
                        lhbVar.f();
                        z = true;
                        setLoading(z);
                    }
                }
                z = false;
                setLoading(z);
            }
            String str = (ihbVar == null || (str = ihbVar.c) == null) ? "" : "";
            if (ihbVar != this.E0 || !TextUtils.equals(str, getText())) {
                this.E0 = ihbVar;
                this.H0 = true;
                setText(str);
                this.H0 = false;
            }
            kx3 editText = getEditText();
            if (ihbVar != null) {
                iArr = ihbVar.d;
            }
            editText.setSpokenWords(iArr);
            getEditText().B(j);
        }
    }
}
