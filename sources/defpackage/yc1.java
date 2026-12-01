package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class yc1 extends vqb {
    public final ArrayList D0;
    public ocb E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public wc1 J0;
    public vc1 K0;
    public shc L0;
    public shc M0;
    public final p1 N0;
    public xc1 O0;
    public float P0;

    public yc1(Context context, PointF pointF, int i, klb klbVar) {
        super(context, pointF, i, "", klbVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 15);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new b7(this, (byte) 4));
    }

    public static void v(vv3 vv3Var, int i) {
        if (i == 3) {
            float textSize = vv3Var.getTextSize();
            vv3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, Integer.MIN_VALUE);
            return;
        }
        vv3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<ocb> getSegments() {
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
            shc shcVar = this.L0;
            if (shcVar != null) {
                shcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            shc shcVar = this.L0;
            if (shcVar != null) {
                shcVar.a(Boolean.FALSE);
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

    public void setOnEditing(shc shcVar) {
        this.L0 = shcVar;
    }

    public void setOnSeek(shc shcVar) {
        this.M0 = shcVar;
    }

    public void setPendingProvider(vc1 vc1Var) {
        this.K0 = vc1Var;
    }

    public void setPositionProvider(wc1 wc1Var) {
        this.J0 = wc1Var;
    }

    public void setRangeProvider(xc1 xc1Var) {
        this.O0 = xc1Var;
    }

    public void setSegments(ArrayList<ocb> arrayList) {
        ArrayList<ocb> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        ocb ocbVar = this.E0;
        if (ocbVar != null && !arrayList2.contains(ocbVar) && !this.G0) {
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
        vv3 editText = getEditText();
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

    public final ocb w(int i) {
        int indexOf;
        int i2;
        ocb ocbVar = this.E0;
        ArrayList arrayList = this.D0;
        if (ocbVar == null) {
            indexOf = -1;
        } else {
            indexOf = arrayList.indexOf(ocbVar);
        }
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            ocb ocbVar2 = (ocb) arrayList.get(i2);
            xc1 xc1Var = this.O0;
            if (xc1Var != null) {
                long D = ((tc1) ((red) xc1Var).a).a.D();
                long y = ((tc1) ((red) this.O0).a).a.y();
                if (ocbVar2.b > D) {
                    if (y > D && ocbVar2.a >= y) {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            return ocbVar2;
        }
        return null;
    }

    public final CharSequence x(int i) {
        ocb ocbVar;
        if (this.G0) {
            ocbVar = w(i);
        } else {
            ocbVar = null;
        }
        if (ocbVar == null) {
            return null;
        }
        CharSequence charSequence = ocbVar.c;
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
        yc1 yc1Var = this;
        int i4 = i;
        ArrayList arrayList2 = yc1Var.D0;
        if (!arrayList2.isEmpty() && i4 > 0 && i2 > 0) {
            vv3 vv3Var = new vv3(yc1Var.getContext());
            vv3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            int i5 = 0;
            vv3Var.setBackgroundColor(0);
            vv3Var.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
            if (yc1Var.getTypeface() != null) {
                typeface = yc1Var.getTypeface().b();
            } else {
                typeface = null;
            }
            if (typeface != null) {
                vv3Var.setTypeface(typeface);
            }
            vv3Var.setTextSize(0, yc1Var.getTextSize());
            vv3Var.setBreakStrategy(0);
            if (yc1Var.getType() != 3) {
                vv3Var.setFrameColor(-16777216);
            }
            vv3Var.setHorizontallyScrolling(false);
            vv3Var.setMaxLines(3);
            int i6 = yc1Var.I0;
            if (i6 > 0) {
                vv3Var.setMaxWidth(i6);
            }
            float f4 = 2.0f;
            float width = (yc1Var.getWidth() / 2.0f) + yc1Var.getX();
            float height = (yc1Var.getHeight() / 2.0f) + yc1Var.getY();
            float scaleX = yc1Var.getScaleX();
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                ocb ocbVar = (ocb) arrayList2.get(i7);
                CharSequence charSequence2 = ocbVar.c;
                if (charSequence2 == null) {
                    charSequence = "";
                } else {
                    charSequence = charSequence2.toString();
                }
                if (!charSequence.trim().isEmpty()) {
                    f = width;
                    if (ocbVar.b > ocbVar.a) {
                        vv3Var.setText(charSequence);
                        int i8 = yc1Var.I0;
                        if (i8 > 0) {
                            i3 = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
                        } else {
                            i3 = i5;
                        }
                        vv3Var.measure(i3, i5);
                        int measuredWidth = vv3Var.getMeasuredWidth() + 1;
                        int measuredHeight = vv3Var.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            qjc qjcVar = new qjc();
                            qjcVar.a = (byte) 11;
                            f2 = f4;
                            f3 = height;
                            qjcVar.V = ocbVar.a;
                            qjcVar.W = ocbVar.b;
                            int[] iArr2 = ocbVar.d;
                            if (iArr2 == null) {
                                iArr = null;
                            } else {
                                iArr = (int[]) iArr2.clone();
                            }
                            qjcVar.X = iArr;
                            qjcVar.j = charSequence;
                            qjcVar.b = (byte) yc1Var.getType();
                            qjcVar.l = yc1Var.getSwatch().a;
                            qjcVar.m = yc1Var.getTextSize();
                            qjcVar.n = yc1Var.getTypeface();
                            qjcVar.p = yc1Var.getAlign();
                            qjcVar.q = measuredWidth;
                            qjcVar.r = measuredHeight;
                            float f5 = measuredWidth;
                            float f6 = f5 * scaleX;
                            float f7 = i4;
                            qjcVar.f = f6 / f7;
                            float f8 = measuredHeight;
                            float f9 = f8 * scaleX;
                            float f10 = i2;
                            qjcVar.g = f9 / f10;
                            qjcVar.c = (f - (f6 / f2)) / f7;
                            qjcVar.d = (f3 - (f9 / f2)) / f10;
                            qjcVar.e = (float) ((-yc1Var.getRotation()) * 0.017453292519943295d);
                            qjcVar.y = f / f7;
                            qjcVar.z = f3 / f10;
                            qjcVar.w = f5 / f7;
                            qjcVar.x = f8 / f10;
                            qjcVar.v = scaleX;
                            arrayList.add(qjcVar);
                            i7++;
                            yc1Var = this;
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
                yc1Var = this;
                i4 = i;
                f4 = f2;
                width = f;
                height = f3;
                i5 = 0;
            }
        }
    }

    public final void z() {
        wc1 wc1Var;
        int[] iArr;
        ocb ocbVar;
        boolean z;
        if (!this.G0 && (wc1Var = this.J0) != null && !this.s) {
            long j = wc1Var.get();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.D0;
                iArr = null;
                if (i < arrayList.size()) {
                    ocbVar = (ocb) arrayList.get(i);
                    if (j >= ocbVar.a && j < ocbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    ocbVar = null;
                    break;
                }
            }
            vc1 vc1Var = this.K0;
            if (vc1Var != null) {
                if (ocbVar == null) {
                    rcb rcbVar = (rcb) ((ng0) vc1Var).b;
                    if (rcbVar.o && !rcbVar.h && !rcbVar.e(rcb.a(j))) {
                        rcbVar.f();
                        z = true;
                        setLoading(z);
                    }
                }
                z = false;
                setLoading(z);
            }
            String str = (ocbVar == null || (str = ocbVar.c) == null) ? "" : "";
            if (ocbVar != this.E0 || !TextUtils.equals(str, getText())) {
                this.E0 = ocbVar;
                this.H0 = true;
                setText(str);
                this.H0 = false;
            }
            vv3 editText = getEditText();
            if (ocbVar != null) {
                iArr = ocbVar.d;
            }
            editText.setSpokenWords(iArr);
            getEditText().A(j);
        }
    }
}
