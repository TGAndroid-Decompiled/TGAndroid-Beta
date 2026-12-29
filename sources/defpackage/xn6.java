package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class xn6 extends axa implements pu5 {
    public final TextView H;
    public String I;
    public String J;
    public boolean K;
    public boolean L;
    public Bundle M;
    public boolean N;
    public final ic9 O;
    public final ic9 P;
    public boolean Q;
    public final qu5 R;
    public TLRPC.FileLocation S;
    public TLRPC.FileLocation T;
    public final kp6 U;
    public final w48 a;
    public final w48 b;
    public final EditTextBoldCursor c;
    public final EditTextBoldCursor d;
    public final od0 e;
    public final sd0 f;
    public final u91 h;
    public final rj1 n;
    public final sj1 r;
    public AnimatorSet s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public xn6(kp6 kp6Var, Context context) {
        super(context);
        int i;
        int i2;
        float f;
        this.U = kp6Var;
        this.N = false;
        this.Q = true;
        setOrientation(1);
        qu5 qu5Var = new qu5(0, false, false);
        this.R = qu5Var;
        qu5Var.L = true;
        qu5Var.N = false;
        qu5Var.K = false;
        qu5Var.O = false;
        qu5Var.a = kp6Var;
        qu5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, euh.r(78, 78, 1));
        sd0 sd0Var = new sd0((ule) null);
        this.f = sd0Var;
        od0 od0Var = new od0((byte) 7, context, this);
        this.e = od0Var;
        od0Var.setRoundRadius(nm.M(64.0f));
        sd0Var.f(13);
        sd0Var.j(5L, null, null, null);
        od0Var.setImageDrawable(sd0Var);
        frameLayout.addView(od0Var, euh.c(-1.0f, -1));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        u91 u91Var = new u91(this, context, paint, (byte) 14);
        this.h = u91Var;
        frameLayout.addView(u91Var, euh.c(-1.0f, -1));
        u91Var.setOnClickListener(new View.OnClickListener(this) {
            public final xn6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                xn6 xn6Var = this.b;
                switch (b) {
                    case 0:
                        rj1 rj1Var = xn6Var.n;
                        ic9 ic9Var = xn6Var.O;
                        qu5 qu5Var2 = xn6Var.R;
                        if (xn6Var.S != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        qu5Var2.n(z, new jm6(xn6Var, (byte) 1), new n1(xn6Var, (byte) 26), 0);
                        xn6Var.Q = false;
                        rj1Var.setAnimation(ic9Var);
                        ic9Var.I(0);
                        ic9Var.L(43);
                        rj1Var.d();
                        return;
                    default:
                        if (xn6Var.U.Z.getTag() == null) {
                            xn6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        ic9 ic9Var = new ic9(2131623959, nm.M(70.0f), nm.M(70.0f), false, null);
        this.O = ic9Var;
        this.P = new ic9(2131623967, nm.M(70.0f), nm.M(70.0f), false, null);
        rj1 rj1Var = new rj1((byte) 5, context, this);
        this.n = rj1Var;
        rj1Var.setScaleType(ImageView.ScaleType.CENTER);
        rj1Var.setAnimation(ic9Var);
        rj1Var.setEnabled(false);
        rj1Var.setClickable(false);
        frameLayout.addView(rj1Var, euh.c(-1.0f, -1));
        rj1Var.addOnAttachStateChangeListener(new wn6(this));
        sj1 sj1Var = new sj1(this, context, (byte) 2);
        this.r = sj1Var;
        sj1Var.setSize(nm.M(30.0f));
        sj1Var.setProgressColor(-1);
        frameLayout.addView(sj1Var, euh.c(-1.0f, -1));
        o(false);
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setText(fj6.M0(2131745869, null));
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(nm.o());
        textView.setLineSpacing(nm.M(2.0f), 1.0f);
        textView.setGravity(1);
        addView(textView, euh.t(-2, -2, 1, 8, 12, 8, 0));
        TextView textView2 = new TextView(context);
        this.w = textView2;
        textView2.setText(fj6.M0(2131745870, "RegisterText2"));
        textView2.setGravity(1);
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView2, euh.t(-2, -2, 1, 8, 6, 8, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        addView(frameLayout2, euh.k(8.0f, 21.0f, 8.0f, 0.0f, -1, -2));
        w48 w48Var = new w48(context, null);
        this.a = w48Var;
        w48Var.setText(fj6.M0(2131750612, null));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(nm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435461);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(8192);
        editTextBoldCursor.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final xn6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                xn6 xn6Var = this.b;
                switch (b) {
                    case 0:
                        w48 w48Var2 = xn6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        w48Var2.b(f2, f2, true);
                        return;
                    default:
                        w48 w48Var3 = xn6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        w48Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        w48Var.e(editTextBoldCursor);
        w48Var.addView(editTextBoldCursor, euh.e(-1, -2, 48));
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final xn6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i3, KeyEvent keyEvent) {
                byte b = r2;
                xn6 xn6Var = this.b;
                switch (b) {
                    case 0:
                        if (i3 != 5) {
                            return false;
                        }
                        xn6Var.d.requestFocus();
                        return true;
                    default:
                        if (i3 != 6 && i3 != 5) {
                            return false;
                        }
                        xn6Var.h(null);
                        return true;
                }
            }
        });
        w48 w48Var2 = new w48(context, null);
        this.b = w48Var2;
        w48Var2.setText(fj6.M0(2131748668, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(nm.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(8192);
        editTextBoldCursor2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final xn6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                xn6 xn6Var = this.b;
                switch (b) {
                    case 0:
                        w48 w48Var22 = xn6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        w48Var22.b(f2, f2, true);
                        return;
                    default:
                        w48 w48Var3 = xn6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        w48Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        w48Var2.e(editTextBoldCursor2);
        w48Var2.addView(editTextBoldCursor2, euh.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final xn6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i3, KeyEvent keyEvent) {
                byte b = r2;
                xn6 xn6Var = this.b;
                switch (b) {
                    case 0:
                        if (i3 != 5) {
                            return false;
                        }
                        xn6Var.d.requestFocus();
                        return true;
                    default:
                        if (i3 != 6 && i3 != 5) {
                            return false;
                        }
                        xn6Var.h(null);
                        return true;
                }
            }
        });
        boolean Q1 = nm.Q1();
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean hasFocus2 = editTextBoldCursor2.hasFocus();
        frameLayout2.removeAllViews();
        if (Q1) {
            LinearLayout linearLayout = new LinearLayout(kp6Var.getParentActivity());
            linearLayout.setOrientation(0);
            w48Var.setText(fj6.M0(2131750611, null));
            w48Var2.setText(fj6.M0(2131748667, null));
            linearLayout.addView(w48Var, euh.m(1.0f, 0, -2, 0, 8, 0));
            linearLayout.addView(w48Var2, euh.m(1.0f, 0, -2, 8, 0, 0));
            frameLayout2.addView(linearLayout);
            if (hasFocus) {
                editTextBoldCursor.requestFocus();
                nm.J3(editTextBoldCursor);
            } else if (hasFocus2) {
                editTextBoldCursor2.requestFocus();
                nm.J3(editTextBoldCursor2);
            }
        } else {
            w48Var.setText(fj6.M0(2131750612, null));
            w48Var2.setText(fj6.M0(2131748668, null));
            frameLayout2.addView(w48Var, euh.d(-1, -2.0f, 48, 8.0f, 0.0f, 8.0f, 0.0f));
            frameLayout2.addView(w48Var2, euh.d(-1, -2.0f, 48, 8.0f, 82.0f, 8.0f, 0.0f));
        }
        TextView textView3 = new TextView(context);
        this.x = textView3;
        textView3.setText(fj6.M0(2131752515, "CancelRegistration"));
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView3.setGravity(i | 1);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(nm.M(2.0f), 1.0f);
        textView3.setPadding(0, nm.M(24.0f), 0, 0);
        textView3.setVisibility(8);
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView3, euh.t(-2, -2, i2 | 48, 0, 20, 0, 0));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final xn6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                xn6 xn6Var = this.b;
                switch (b) {
                    case 0:
                        rj1 rj1Var2 = xn6Var.n;
                        ic9 ic9Var2 = xn6Var.O;
                        qu5 qu5Var2 = xn6Var.R;
                        if (xn6Var.S != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        qu5Var2.n(z, new jm6(xn6Var, (byte) 1), new n1(xn6Var, (byte) 26), 0);
                        xn6Var.Q = false;
                        rj1Var2.setAnimation(ic9Var2);
                        ic9Var2.I(0);
                        ic9Var2.L(43);
                        rj1Var2.d();
                        return;
                    default:
                        if (xn6Var.U.Z.getTag() == null) {
                            xn6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        addView(frameLayout3, euh.r(-1, -1, 83));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setMovementMethod(new jm((byte) 0));
        if (nm.Q1()) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView4.setTextSize(1, f);
        textView4.setLineSpacing(nm.M(2.0f), 1.0f);
        textView4.setGravity(16);
        frameLayout3.addView(textView4, euh.d(-2, 56.0f, 83, 14.0f, 0.0f, 70.0f, 32.0f));
        cc7.b(textView4);
        String M0 = fj6.M0(2131743612, "TermsOfServiceLogin");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new s41(this, (byte) 9), indexOf, lastIndexOf - 1, 33);
        }
        textView4.setText(spannableStringBuilder);
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        kp6 kp6Var = this.U;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kp6Var.getParentActivity());
            String M0 = fj6.M0(2131742259, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131754033, "AreYouSureRegistration");
            alertDialog$Builder.g(fj6.M0(2131744261, "Stop"), new qn6(this, (byte) 0));
            alertDialog$Builder.j(fj6.M0(2131751694, "Continue"), null);
            kp6Var.showDialog(zeVar);
            return false;
        }
        kp6Var.O1(true, true);
        this.N = false;
        this.M = null;
        return true;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void e() {
        this.N = false;
    }

    @Override
    public gn8 getCloseIntoObject() {
        return null;
    }

    @Override
    public String getHeaderName() {
        return fj6.M0(2131742121, "YourName");
    }

    @Override
    public String getInitialSearchString() {
        return null;
    }

    @Override
    public final void h(String str) {
        boolean z;
        int i;
        if (this.N) {
            return;
        }
        kp6 kp6Var = this.U;
        icd icdVar = kp6Var.y0;
        if (icdVar != null && icdVar.popup) {
            q(true);
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor.length() == 0) {
            kp6.U1(this.a, true);
            return;
        }
        this.N = true;
        boolean z2 = this.K;
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        if (z2) {
            ?? tLMethod = new TLMethod();
            tLMethod.first_name = editTextBoldCursor.getText().toString();
            tLMethod.last_name = editTextBoldCursor2.getText().toString();
            z = tLMethod;
        } else {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.auto_code_entry = this.L;
            tLMethod2.phone_code_hash = this.J;
            tLMethod2.phone_number = this.I;
            tLMethod2.first_name = editTextBoldCursor.getText().toString();
            tLMethod2.last_name = editTextBoldCursor2.getText().toString();
            z = tLMethod2;
        }
        kp6Var.R1(0, true);
        i = ((e) kp6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequestTyped(z, new lc((byte) 0), new jz4(this, (byte) 16), 10);
    }

    @Override
    public final void j() {
        TextView textView = this.y;
        if (textView != null) {
            if (this.U.f) {
                textView.setAlpha(1.0f);
            } else {
                textView.setAlpha(0.0f);
                textView.animate().alpha(1.0f).setDuration(200L).setStartDelay(300L).setInterpolator(nm.F).start();
            }
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.requestFocus();
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            nm.J3(editTextBoldCursor);
        }
        nm.i3(new jm6(this, (byte) 3), kp6.G0);
    }

    @Override
    public final void k(Bundle bundle) {
        byte[] decode;
        Bundle bundle2 = bundle.getBundle("registerview_params");
        this.M = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        try {
            String string = bundle.getString("terms");
            if (string != null && (decode = Base64.decode(string, 0)) != null) {
                SerializedData serializedData = new SerializedData(decode);
                this.U.y0 = icd.a(serializedData, serializedData.readInt32(false), false);
                serializedData.cleanup();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        String string2 = bundle.getString("registerview_first");
        if (string2 != null) {
            this.c.setText(string2);
        }
        String string3 = bundle.getString("registerview_last");
        if (string3 != null) {
            this.d.setText(string3);
        }
    }

    @Override
    public final void l(Bundle bundle) {
        String obj = this.c.getText().toString();
        if (obj.length() != 0) {
            bundle.putString("registerview_first", obj);
        }
        String obj2 = this.d.getText().toString();
        if (obj2.length() != 0) {
            bundle.putString("registerview_last", obj2);
        }
        kp6 kp6Var = this.U;
        icd icdVar = kp6Var.y0;
        if (icdVar != null) {
            SerializedData serializedData = new SerializedData(icdVar.getObjectSize());
            kp6Var.y0.serializeToStream(serializedData);
            bundle.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
            serializedData.cleanup();
        }
        Bundle bundle2 = this.M;
        if (bundle2 != null) {
            bundle.putBundle("registerview_params", bundle2);
        }
    }

    @Override
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        this.c.setText("");
        this.d.setText("");
        this.I = bundle.getString("phoneFormated");
        this.J = bundle.getString("phoneHash");
        this.K = bundle.getBoolean("fromFirebasePhoneNumberVerification");
        this.L = bundle.getBoolean("autoCodeEntry");
        this.M = bundle;
    }

    public final void n() {
        this.y.animate().alpha(0.0f).setDuration(150L).setStartDelay(0L).setInterpolator(nm.G).start();
    }

    public final void o(boolean z) {
        rj1 rj1Var = this.n;
        if (rj1Var == null) {
            return;
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s = null;
        }
        sj1 sj1Var = this.r;
        if (z) {
            this.s = new AnimatorSet();
            rj1Var.setVisibility(0);
            AnimatorSet animatorSet2 = this.s;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(rj1Var, property, 1.0f), ObjectAnimator.ofFloat(sj1Var, property, 0.0f));
            this.s.setDuration(180L);
            this.s.addListener(new ui4(this, (byte) 25));
            this.s.start();
            return;
        }
        rj1Var.setAlpha(1.0f);
        rj1Var.setVisibility(0);
        sj1Var.setAlpha(0.0f);
        sj1Var.setVisibility(4);
    }

    @Override
    public final void p(g6c g6cVar, g6c g6cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new un6(this, photoSize2, photoSize, (byte) 0));
    }

    public final void q(boolean z) {
        kp6 kp6Var = this.U;
        if (kp6Var.y0 == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kp6Var.getParentActivity());
        String M0 = fj6.M0(2131743613, "TermsOfService");
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        if (z) {
            alertDialog$Builder.j(fj6.M0(2131754712, "Accept"), new qn6(this, (byte) 1));
            alertDialog$Builder.g(fj6.M0(2131751527, "Decline"), new qn6(this, (byte) 2));
        } else {
            alertDialog$Builder.j(fj6.M0(2131747363, "OK"), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kp6Var.y0.text);
        dc7.b(spannableStringBuilder, kp6Var.y0.entities, false, false, false, false, 0);
        zeVar.X = spannableStringBuilder;
        kp6Var.showDialog(zeVar);
    }

    @Override
    public final void updateColors() {
        this.f.invalidateSelf();
        int i = yle.A6;
        this.H.setTextColor(yle.v0(null, i, false));
        int i2 = yle.x6;
        this.w.setTextColor(yle.v0(null, i2, false));
        int v0 = yle.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.c;
        editTextBoldCursor.setTextColor(v0);
        int i3 = yle.f6;
        editTextBoldCursor.setCursorColor(yle.v0(null, i3, false));
        int v02 = yle.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        editTextBoldCursor2.setTextColor(v02);
        editTextBoldCursor2.setCursorColor(yle.v0(null, i3, false));
        this.x.setTextColor(yle.v0(null, yle.k6, false));
        int v03 = yle.v0(null, i2, false);
        TextView textView = this.y;
        textView.setTextColor(v03);
        textView.setLinkTextColor(yle.v0(null, yle.D6, false));
        this.a.f();
        this.b.f();
    }

    @Override
    public final void c0() {
    }

    @Override
    public final void N(float f) {
    }

    @Override
    public final void W(boolean z, boolean z2) {
    }
}
