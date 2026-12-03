package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.Timer;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class w58 extends usa implements zr7, otb {
    public int E;
    public int F;
    public double G;
    public double H;
    public boolean I;
    public boolean J;
    public boolean K;
    public String L;
    public final int M;
    public int N;
    public String O;
    public int P;
    public int Q;
    public final a68 R;
    public String a;
    public String b;
    public final LinearLayout c;
    public EditTextBoldCursor[] d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final xb n;
    public final xb r;
    public final x58 s;
    public Timer w;
    public Timer x;
    public final Object y;

    public w58(a68 a68Var, Context context, int i) {
        super(context);
        int i2;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        this.R = a68Var;
        this.y = new Object();
        this.E = 60000;
        this.F = 15000;
        this.L = "";
        this.O = "*";
        this.M = i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.e = textView;
        int i9 = wtb.D6;
        uub.X(textView, i9, null);
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(ol.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        int i10 = wtb.G6;
        ig4.w(textView2, i10, null, 1, 18.0f);
        if (of6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView2.setGravity(i2);
        textView2.setLineSpacing(ol.M(2.0f), 1.0f);
        textView2.setGravity(49);
        if (i == 3) {
            if (of6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView.setGravity(i5 | 48);
            FrameLayout frameLayout = new FrameLayout(context);
            if (of6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            addView(frameLayout, sye.r(-2, -2, i6));
            ImageView k = ig4.k(context, 2131232538);
            boolean z = of6.a0;
            if (z) {
                f = 2.0f;
                frameLayout.addView(k, sye.d(64, 76.0f, 19, 2.0f, 2.0f, 0.0f, 0.0f));
                if (of6.a0) {
                    i8 = 5;
                } else {
                    i8 = 3;
                }
                frameLayout.addView(textView, sye.d(-1, -2.0f, i8, 82.0f, 0.0f, 0.0f, 0.0f));
            } else {
                f = 2.0f;
                if (z) {
                    i7 = 5;
                } else {
                    i7 = 3;
                }
                frameLayout.addView(textView, sye.d(-1, -2.0f, i7, 0.0f, 0.0f, 82.0f, 0.0f));
                frameLayout.addView(k, sye.d(64, 76.0f, 21, 0.0f, 2.0f, 0.0f, 2.0f));
            }
        } else {
            f = 2.0f;
            textView.setGravity(49);
            FrameLayout frameLayout2 = new FrameLayout(context);
            addView(frameLayout2, sye.r(-2, -2, 49));
            if (i == 1) {
                ImageView k2 = ig4.k(context, 2131232767);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                uub.s(k2, i10, null, mode);
                frameLayout2.addView(k2, sye.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                this.h = imageView;
                imageView.setImageResource(2131232765);
                uub.s(imageView, wtb.P9, null, mode);
                frameLayout2.addView(imageView, sye.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(of6.M0(2131745287, null));
            } else {
                ImageView imageView2 = new ImageView(context);
                this.h = imageView2;
                imageView2.setImageResource(2131232766);
                uub.s(imageView2, wtb.P9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout2.addView(imageView2, sye.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(of6.M0(2131745281, null));
            }
            addView(textView2, sye.t(-2, -2, 49, 0, 18, 0, 0));
            addView(textView, sye.t(-2, -2, 49, 0, 17, 0, 0));
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, sye.r(-2, 36, 1));
        if (i == 3) {
            linearLayout.setVisibility(8);
        }
        xb xbVar = new xb(context, (byte) 27);
        this.n = xbVar;
        uub.X(xbVar, i9, null);
        xbVar.setLineSpacing(ol.M(f), 1.0f);
        if (i == 3) {
            xbVar.setTextSize(1, 14.0f);
            if (of6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            addView(xbVar, sye.r(-2, -2, i3));
            ?? view = new View(context);
            Paint paint = new Paint();
            view.a = paint;
            Paint paint2 = new Paint();
            view.b = paint2;
            paint.setColor(wtb.w0(null, wtb.Xi, false));
            paint2.setColor(wtb.w0(null, wtb.Yi, false));
            this.s = view;
            if (of6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            xbVar.setGravity(i4);
            addView((View) view, sye.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 3));
        } else {
            xbVar.setPadding(0, ol.M(f), 0, ol.M(10.0f));
            xbVar.setTextSize(1, 15.0f);
            xbVar.setGravity(49);
            addView(xbVar, sye.r(-2, -2, 49));
        }
        xb xbVar2 = new xb(context, (byte) 28);
        this.r = xbVar2;
        uub.X(xbVar2, wtb.q6, null);
        xbVar2.setLineSpacing(ol.M(f), 1.0f);
        xbVar2.setPadding(0, ol.M(f), 0, ol.M(10.0f));
        xbVar2.setTextSize(1, 15.0f);
        xbVar2.setGravity(49);
        if (i == 1) {
            xbVar2.setText(of6.M0(2131751400, null));
        } else {
            xbVar2.setText(of6.M0(2131751406, null));
        }
        addView(xbVar2, sye.r(-2, -2, 49));
        xbVar2.setOnClickListener(new nv7(this, (byte) 7));
    }

    public String getCode() {
        if (this.d == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.d;
            if (i < editTextBoldCursorArr.length) {
                sb.append(ec8.i(editTextBoldCursorArr[i].getText().toString(), false));
                i++;
            } else {
                return sb.toString();
            }
        }
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        int i;
        a68 a68Var = this.R;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(a68Var.getParentActivity());
            String M0 = of6.M0(2131689472, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.M0(2131744466, null);
            alertDialog$Builder.j(of6.M0(2131751728, null), null);
            alertDialog$Builder.g(of6.M0(2131744484, null), new r58(this, (byte) 0));
            a68Var.showDialog(pdVar);
            return false;
        }
        TLRPC.TL_auth_cancelCode tL_auth_cancelCode = new TLRPC.TL_auth_cancelCode();
        tL_auth_cancelCode.phone_number = this.a;
        tL_auth_cancelCode.phone_code_hash = this.b;
        i = ((e) a68Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_cancelCode, new ng2((byte) 0), 2);
        r();
        q();
        int i2 = this.M;
        if (i2 == 2) {
            ol.z3(false);
            ds7.e().n(this, ds7.j4);
        } else if (i2 == 3) {
            ol.y3(false);
            ds7.e().n(this, ds7.k4);
        }
        this.J = false;
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (this.J && (editTextBoldCursorArr = this.d) != null) {
            if (i == ds7.j4) {
                editTextBoldCursorArr[0].setText(String.valueOf(objArr[0]));
                h(null);
            } else if (i == ds7.k4) {
                String valueOf = String.valueOf(objArr[0]);
                if (ol.x(this.O, valueOf)) {
                    this.I = true;
                    this.d[0].setText(valueOf);
                    this.I = false;
                    h(null);
                }
            }
        }
    }

    @Override
    public final void e() {
        this.K = false;
    }

    @Override
    public final void f() {
        int i = this.M;
        if (i == 2) {
            ol.z3(false);
            ds7.e().n(this, ds7.j4);
        } else if (i == 3) {
            ol.y3(false);
            ds7.e().n(this, ds7.k4);
        }
        this.J = false;
        r();
        q();
    }

    @Override
    public final void h(String str) {
        int i;
        if (this.K) {
            return;
        }
        String code = getCode();
        if (TextUtils.isEmpty(code)) {
            ol.A3(this.c);
            return;
        }
        this.K = true;
        int i2 = this.M;
        if (i2 == 2) {
            ol.z3(false);
            ds7.e().n(this, ds7.j4);
        } else if (i2 == 3) {
            ol.y3(false);
            ds7.e().n(this, ds7.k4);
        }
        this.J = false;
        a68 a68Var = this.R;
        a68Var.Q1(true, true);
        TL_account.verifyPhone verifyphone = new TL_account.verifyPhone();
        verifyphone.phone_number = this.a;
        verifyphone.phone_code = code;
        verifyphone.phone_code_hash = this.b;
        r();
        a68Var.B1();
        i = ((e) a68Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(verifyphone, new qp7(this, verifyphone, (byte) 3), 2);
    }

    @Override
    public final void j() {
        LinearLayout linearLayout = this.c;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            for (int length = this.d.length - 1; length >= 0; length--) {
                if (length == 0 || this.d[length].length() != 0) {
                    this.d[length].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = this.d[length];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    ol.F3(this.d[length]);
                    return;
                }
            }
        }
    }

    @Override
    public final void m(Bundle bundle, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (bundle != null) {
            this.J = true;
            int i9 = this.M;
            if (i9 == 2) {
                ol.z3(true);
                ds7.e().a(this, ds7.j4);
            } else if (i9 == 3) {
                ol.y3(true);
                ds7.e().a(this, ds7.k4);
            }
            this.a = bundle.getString("phone");
            this.b = bundle.getString("phoneHash");
            int i10 = bundle.getInt("timeout");
            this.E = i10;
            this.Q = i10;
            this.N = bundle.getInt("nextType");
            this.O = bundle.getString("pattern");
            int i11 = bundle.getInt("length");
            this.P = i11;
            if (i11 == 0) {
                i11 = 5;
                this.P = 5;
            }
            EditTextBoldCursor[] editTextBoldCursorArr = this.d;
            CharSequence charSequence = "";
            if (editTextBoldCursorArr != null && editTextBoldCursorArr.length == i11) {
                int i12 = 0;
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr2 = this.d;
                    if (i12 >= editTextBoldCursorArr2.length) {
                        break;
                    }
                    editTextBoldCursorArr2[i12].setText("");
                    i12++;
                }
            } else {
                this.d = new EditTextBoldCursor[i11];
                for (final int i13 = 0; i13 < this.P; i13++) {
                    this.d[i13] = new EditTextBoldCursor(getContext());
                    EditTextBoldCursor editTextBoldCursor = this.d[i13];
                    int i14 = wtb.G6;
                    uub.X(editTextBoldCursor, i14, null);
                    uub.v(this.d[i13], i14, null);
                    this.d[i13].setCursorSize(ol.M(20.0f));
                    this.d[i13].setCursorWidth(1.5f);
                    Drawable mutate = getResources().getDrawable(2131232704).mutate();
                    uub.x(this, mutate, wtb.l6, null, PorterDuff.Mode.MULTIPLY);
                    this.d[i13].setBackgroundDrawable(mutate);
                    this.d[i13].setImeOptions(268435461);
                    this.d[i13].setTextSize(1, 20.0f);
                    this.d[i13].setMaxLines(1);
                    this.d[i13].setTypeface(ol.o());
                    this.d[i13].setPadding(0, 0, 0, 0);
                    this.d[i13].setGravity(49);
                    EditTextBoldCursor[] editTextBoldCursorArr3 = this.d;
                    if (i9 == 3) {
                        editTextBoldCursorArr3[i13].setEnabled(false);
                        this.d[i13].setInputType(0);
                        this.d[i13].setVisibility(8);
                    } else {
                        editTextBoldCursorArr3[i13].setInputType(3);
                    }
                    EditTextBoldCursor editTextBoldCursor2 = this.d[i13];
                    if (i13 != this.P - 1) {
                        i = 7;
                    } else {
                        i = 0;
                    }
                    this.c.addView(editTextBoldCursor2, sye.t(34, 36, 1, 0, 0, i, 0));
                    this.d[i13].addTextChangedListener(new t58(this, i13));
                    this.d[i13].setOnKeyListener(new View.OnKeyListener() {
                        @Override
                        public final boolean onKey(View view, int i15, KeyEvent keyEvent) {
                            if (i15 == 67) {
                                w58 w58Var = w58.this;
                                EditTextBoldCursor[] editTextBoldCursorArr4 = w58Var.d;
                                int i16 = i13;
                                if (editTextBoldCursorArr4[i16].length() == 0 && i16 > 0) {
                                    int i17 = i16 - 1;
                                    EditTextBoldCursor editTextBoldCursor3 = w58Var.d[i17];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    w58Var.d[i17].requestFocus();
                                    w58Var.d[i17].dispatchKeyEvent(keyEvent);
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                    });
                    this.d[i13].setOnEditorActionListener(new j(this, (byte) 18));
                }
            }
            x58 x58Var = this.s;
            if (x58Var != null) {
                if (this.N != 0) {
                    i8 = 0;
                } else {
                    i8 = 8;
                }
                x58Var.setVisibility(i8);
            }
            if (this.a == null) {
                return;
            }
            String k = ttb.k(new StringBuilder("+"), this.a, ec8.g());
            if (i9 == 2) {
                charSequence = ol.T2(of6.a0("SentSmsCode", null, 2131745282, of6.a(k)));
            } else if (i9 == 3) {
                charSequence = ol.T2(of6.a0("SentCallCode", null, 2131745285, of6.a(k)));
            } else if (i9 == 4) {
                charSequence = ol.T2(of6.a0("SentCallOnly", null, 2131745284, of6.a(k)));
            }
            this.e.setText(charSequence);
            EditTextBoldCursor[] editTextBoldCursorArr4 = this.d;
            if (i9 != 3) {
                ol.F3(editTextBoldCursorArr4[0]);
                this.d[0].requestFocus();
            } else {
                ol.u1(editTextBoldCursorArr4[0]);
            }
            r();
            q();
            this.G = System.currentTimeMillis();
            xb xbVar = this.r;
            xb xbVar2 = this.n;
            if (i9 == 3) {
                int i15 = this.N;
                i2 = 2;
                if (i15 == 4 || i15 == 2) {
                    xbVar.setVisibility(8);
                    xbVar2.setVisibility(0);
                    int i16 = this.N;
                    if (i16 == 4) {
                        xbVar2.setText(of6.a0("CallText", null, 2131752574, 1, 0));
                    } else if (i16 == 2) {
                        xbVar2.setText(of6.a0("SmsText", null, 2131745010, 1, 0));
                    }
                    p();
                    return;
                }
            } else {
                i2 = 2;
            }
            if (i9 == i2) {
                int i17 = this.N;
                i3 = 0;
                if (i17 == 4 || i17 == 3) {
                    Object[] objArr = new Object[i2];
                    objArr[0] = 2;
                    objArr[1] = 0;
                    xbVar2.setText(of6.a0("CallText", null, 2131752574, objArr));
                    if (this.E < 1000) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    xbVar.setVisibility(i6);
                    if (this.E < 1000) {
                        i7 = 8;
                    } else {
                        i7 = 0;
                    }
                    xbVar2.setVisibility(i7);
                    p();
                    return;
                }
            } else {
                i3 = 0;
            }
            if (i9 == 4 && this.N == 2) {
                Object[] objArr2 = new Object[2];
                objArr2[i3] = 2;
                objArr2[1] = 0;
                xbVar2.setText(of6.a0("SmsText", null, 2131745010, objArr2));
                if (this.E < 1000) {
                    i4 = i3;
                } else {
                    i4 = 8;
                }
                xbVar.setVisibility(i4);
                if (this.E < 1000) {
                    i5 = 8;
                } else {
                    i5 = i3;
                }
                xbVar2.setVisibility(i5);
                p();
                return;
            }
            xbVar2.setVisibility(8);
            xbVar.setVisibility(8);
            o();
        }
    }

    public final void o() {
        if (this.x != null) {
            return;
        }
        this.F = 15000;
        this.x = new Timer();
        this.H = System.currentTimeMillis();
        this.x.schedule(new yy3(this, (byte) 2), 0L, 1000L);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if (this.M != 3 && this.h != null) {
            int bottom = this.e.getBottom();
            int measuredHeight = getMeasuredHeight() - bottom;
            xb xbVar = this.r;
            if (xbVar.getVisibility() == 0) {
                int measuredHeight2 = xbVar.getMeasuredHeight();
                i5 = (measuredHeight + bottom) - measuredHeight2;
                xbVar.layout(xbVar.getLeft(), i5, xbVar.getRight(), measuredHeight2 + i5);
            } else {
                xb xbVar2 = this.n;
                if (xbVar2.getVisibility() == 0) {
                    int measuredHeight3 = xbVar2.getMeasuredHeight();
                    i5 = (measuredHeight + bottom) - measuredHeight3;
                    xbVar2.layout(xbVar2.getLeft(), i5, xbVar2.getRight(), measuredHeight3 + i5);
                } else {
                    i5 = measuredHeight + bottom;
                }
            }
            LinearLayout linearLayout = this.c;
            int measuredHeight4 = linearLayout.getMeasuredHeight();
            int g = np8.g(i5 - bottom, measuredHeight4, 2, bottom);
            linearLayout.layout(linearLayout.getLeft(), g, linearLayout.getRight(), measuredHeight4 + g);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ImageView imageView;
        super.onMeasure(i, i2);
        if (this.M != 3 && (imageView = this.h) != null) {
            int M = ol.M(35.0f) + this.e.getMeasuredHeight() + this.f.getMeasuredHeight() + imageView.getMeasuredHeight();
            int M2 = ol.M(80.0f);
            int M3 = ol.M(291.0f);
            a68 a68Var = this.R;
            if (a68Var.t0 - M < M2) {
                setMeasuredDimension(getMeasuredWidth(), M + M2);
            } else {
                setMeasuredDimension(getMeasuredWidth(), Math.min(a68Var.t0, M3));
            }
        }
    }

    public final void p() {
        if (this.w != null) {
            return;
        }
        Timer timer = new Timer();
        this.w = timer;
        timer.schedule(new v58(this), 0L, 1000L);
    }

    public final void q() {
        try {
            synchronized (this.y) {
                Timer timer = this.x;
                if (timer != null) {
                    timer.cancel();
                    this.x = null;
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void r() {
        try {
            synchronized (this.y) {
                Timer timer = this.w;
                if (timer != null) {
                    timer.cancel();
                    this.w = null;
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void s() {
        int i;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.a);
        this.K = true;
        a68 a68Var = this.R;
        a68Var.B1();
        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
        tL_auth_resendCode.phone_number = this.a;
        tL_auth_resendCode.phone_code_hash = this.b;
        i = ((e) a68Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new ea5(this, bundle, tL_auth_resendCode, (byte) 25), 2);
    }

    @Override
    public final void updateColors() {
        try {
            if (this.d != null) {
                int i = 0;
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.d;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            editTextBoldCursor.setCursorColor(wtb.w0(null, wtb.G6, false));
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
