package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class yd1 extends wvb {
    public final ArrayList D0;
    public phb E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public wd1 J0;
    public vd1 K0;
    public xmc L0;
    public xmc M0;
    public final p1 N0;
    public xd1 O0;
    public float P0;

    public yd1(Context context, PointF pointF, int i, jqb jqbVar) {
        super(context, pointF, i, "", jqbVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 15);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new d7(this, (byte) 4));
    }

    public static void v(mx3 mx3Var, int i) {
        if (i == 3) {
            float textSize = mx3Var.getTextSize();
            mx3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, Integer.MIN_VALUE);
            return;
        }
        mx3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<phb> getSegments() {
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
            xmc xmcVar = this.L0;
            if (xmcVar != null) {
                xmcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            xmc xmcVar = this.L0;
            if (xmcVar != null) {
                xmcVar.a(Boolean.FALSE);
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

    public void setOnEditing(xmc xmcVar) {
        this.L0 = xmcVar;
    }

    public void setOnSeek(xmc xmcVar) {
        this.M0 = xmcVar;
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

    public void setSegments(ArrayList<phb> arrayList) {
        ArrayList<phb> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        phb phbVar = this.E0;
        if (phbVar != null && !arrayList2.contains(phbVar) && !this.G0) {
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
        mx3 editText = getEditText();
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

    public final phb w(int i) {
        int indexOf;
        int i2;
        phb phbVar = this.E0;
        ArrayList arrayList = this.D0;
        if (phbVar == null) {
            indexOf = -1;
        } else {
            indexOf = arrayList.indexOf(phbVar);
        }
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            phb phbVar2 = (phb) arrayList.get(i2);
            xd1 xd1Var = this.O0;
            if (xd1Var != null) {
                long T = ((td1) ((akd) xd1Var).a).a.T();
                long K = ((td1) ((akd) this.O0).a).a.K();
                if (phbVar2.b > T) {
                    if (K > T && phbVar2.a >= K) {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            return phbVar2;
        }
        return null;
    }

    public final CharSequence x(int i) {
        phb phbVar;
        if (this.G0) {
            phbVar = w(i);
        } else {
            phbVar = null;
        }
        if (phbVar == null) {
            return null;
        }
        CharSequence charSequence = phbVar.c;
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
            mx3 mx3Var = new mx3(yd1Var.getContext());
            mx3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            int i5 = 0;
            mx3Var.setBackgroundColor(0);
            mx3Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
            if (yd1Var.getTypeface() != null) {
                typeface = yd1Var.getTypeface().b();
            } else {
                typeface = null;
            }
            if (typeface != null) {
                mx3Var.setTypeface(typeface);
            }
            mx3Var.setTextSize(0, yd1Var.getTextSize());
            mx3Var.setBreakStrategy(0);
            if (yd1Var.getType() != 3) {
                mx3Var.setFrameColor(-16777216);
            }
            mx3Var.setHorizontallyScrolling(false);
            mx3Var.setMaxLines(3);
            int i6 = yd1Var.I0;
            if (i6 > 0) {
                mx3Var.setMaxWidth(i6);
            }
            float f4 = 2.0f;
            float width = (yd1Var.getWidth() / 2.0f) + yd1Var.getX();
            float height = (yd1Var.getHeight() / 2.0f) + yd1Var.getY();
            float scaleX = yd1Var.getScaleX();
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                phb phbVar = (phb) arrayList2.get(i7);
                CharSequence charSequence2 = phbVar.c;
                if (charSequence2 == null) {
                    charSequence = "";
                } else {
                    charSequence = charSequence2.toString();
                }
                if (!charSequence.trim().isEmpty()) {
                    f = width;
                    if (phbVar.b > phbVar.a) {
                        mx3Var.setText(charSequence);
                        int i8 = yd1Var.I0;
                        if (i8 > 0) {
                            i3 = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
                        } else {
                            i3 = i5;
                        }
                        mx3Var.measure(i3, i5);
                        int measuredWidth = mx3Var.getMeasuredWidth() + 1;
                        int measuredHeight = mx3Var.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            voc vocVar = new voc();
                            vocVar.a = (byte) 11;
                            f2 = f4;
                            f3 = height;
                            vocVar.V = phbVar.a;
                            vocVar.W = phbVar.b;
                            int[] iArr2 = phbVar.d;
                            if (iArr2 == null) {
                                iArr = null;
                            } else {
                                iArr = (int[]) iArr2.clone();
                            }
                            vocVar.X = iArr;
                            vocVar.j = charSequence;
                            vocVar.b = (byte) yd1Var.getType();
                            vocVar.l = yd1Var.getSwatch().a;
                            vocVar.m = yd1Var.getTextSize();
                            vocVar.n = yd1Var.getTypeface();
                            vocVar.p = yd1Var.getAlign();
                            vocVar.q = measuredWidth;
                            vocVar.r = measuredHeight;
                            float f5 = measuredWidth;
                            float f6 = f5 * scaleX;
                            float f7 = i4;
                            vocVar.f = f6 / f7;
                            float f8 = measuredHeight;
                            float f9 = f8 * scaleX;
                            float f10 = i2;
                            vocVar.g = f9 / f10;
                            vocVar.c = (f - (f6 / f2)) / f7;
                            vocVar.d = (f3 - (f9 / f2)) / f10;
                            vocVar.e = (float) ((-yd1Var.getRotation()) * 0.017453292519943295d);
                            vocVar.y = f / f7;
                            vocVar.z = f3 / f10;
                            vocVar.w = f5 / f7;
                            vocVar.x = f8 / f10;
                            vocVar.v = scaleX;
                            arrayList.add(vocVar);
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
        phb phbVar;
        boolean z;
        if (!this.G0 && (wd1Var = this.J0) != null && !this.s) {
            long j = wd1Var.get();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.D0;
                iArr = null;
                if (i < arrayList.size()) {
                    phbVar = (phb) arrayList.get(i);
                    if (j >= phbVar.a && j < phbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    phbVar = null;
                    break;
                }
            }
            vd1 vd1Var = this.K0;
            if (vd1Var != null) {
                if (phbVar == null) {
                    shb shbVar = (shb) ((mh0) vd1Var).b;
                    if (shbVar.x && !shbVar.h && !shbVar.i(shb.b(j))) {
                        shbVar.j();
                        z = true;
                        setLoading(z);
                    }
                }
                z = false;
                setLoading(z);
            }
            String str = (phbVar == null || (str = phbVar.c) == null) ? "" : "";
            if (phbVar != this.E0 || !TextUtils.equals(str, getText())) {
                this.E0 = phbVar;
                this.H0 = true;
                setText(str);
                this.H0 = false;
            }
            mx3 editText = getEditText();
            if (phbVar != null) {
                iArr = phbVar.d;
            }
            editText.setSpokenWords(iArr);
            getEditText().B(j);
        }
    }
}
