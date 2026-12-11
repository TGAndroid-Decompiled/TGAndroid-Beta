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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class zl6 extends hva implements kt5 {
    public final TextView E;
    public String F;
    public String G;
    public boolean H;
    public Bundle I;
    public boolean J;
    public final z99 K;
    public final z99 L;
    public boolean M;
    public final lt5 N;
    public TLRPC.FileLocation O;
    public TLRPC.FileLocation P;
    public final nn6 Q;
    public final r18 a;
    public final r18 b;
    public final EditTextBoldCursor c;
    public final EditTextBoldCursor d;
    public final uc0 e;
    public final zc0 f;
    public final k91 h;
    public final lj1 n;
    public final mj1 r;
    public AnimatorSet s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public zl6(nn6 nn6Var, Context context) {
        super(context);
        int i;
        float f;
        this.Q = nn6Var;
        this.J = false;
        this.M = true;
        setOrientation(1);
        lt5 lt5Var = new lt5(0, false, false);
        this.N = lt5Var;
        lt5Var.I = true;
        lt5Var.K = false;
        lt5Var.H = false;
        lt5Var.L = false;
        lt5Var.a = nn6Var;
        lt5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, b1f.r(78, 78, 1));
        zc0 zc0Var = new zc0((ewb) null);
        this.f = zc0Var;
        uc0 uc0Var = new uc0((byte) 7, context, this);
        this.e = uc0Var;
        uc0Var.setRoundRadius(am.M(64.0f));
        zc0Var.f(13);
        zc0Var.j(5L, null, null, null);
        uc0Var.setImageDrawable(zc0Var);
        frameLayout.addView(uc0Var, b1f.c(-1.0f, -1));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        k91 k91Var = new k91(this, context, paint, (byte) 14);
        this.h = k91Var;
        frameLayout.addView(k91Var, b1f.c(-1.0f, -1));
        k91Var.setOnClickListener(new View.OnClickListener(this) {
            public final zl6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                zl6 zl6Var = this.b;
                switch (b) {
                    case 0:
                        lj1 lj1Var = zl6Var.n;
                        z99 z99Var = zl6Var.K;
                        lt5 lt5Var2 = zl6Var.N;
                        if (zl6Var.O != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        lt5Var2.n(z, new nk6(zl6Var, (byte) 1), new o1(zl6Var, (byte) 26), 0);
                        zl6Var.M = false;
                        lj1Var.setAnimation(z99Var);
                        z99Var.I(0);
                        z99Var.L(43);
                        lj1Var.d();
                        return;
                    default:
                        if (zl6Var.Q.W.getTag() == null) {
                            zl6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        z99 z99Var = new z99(2131623959, am.M(70.0f), am.M(70.0f), false, null);
        this.K = z99Var;
        this.L = new z99(2131623967, am.M(70.0f), am.M(70.0f), false, null);
        lj1 lj1Var = new lj1((byte) 4, context, this);
        this.n = lj1Var;
        lj1Var.setScaleType(ImageView.ScaleType.CENTER);
        lj1Var.setAnimation(z99Var);
        lj1Var.setEnabled(false);
        lj1Var.setClickable(false);
        frameLayout.addView(lj1Var, b1f.c(-1.0f, -1));
        lj1Var.addOnAttachStateChangeListener(new yl6(this));
        mj1 mj1Var = new mj1(this, context, (byte) 2);
        this.r = mj1Var;
        mj1Var.setSize(am.M(30.0f));
        mj1Var.setProgressColor(-1);
        frameLayout.addView(mj1Var, b1f.c(-1.0f, -1));
        o(false);
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setText(jh6.M0(2131745996, null));
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(am.o());
        textView.setLineSpacing(am.M(2.0f), 1.0f);
        textView.setGravity(1);
        addView(textView, b1f.t(-2, -2, 1, 8, 12, 8, 0));
        TextView textView2 = new TextView(context);
        this.w = textView2;
        textView2.setText(jh6.M0(2131745997, "RegisterText2"));
        textView2.setGravity(1);
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(am.M(2.0f), 1.0f);
        addView(textView2, b1f.t(-2, -2, 1, 8, 6, 8, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        addView(frameLayout2, b1f.k(8.0f, 21.0f, 8.0f, 0.0f, -1, -2));
        r18 r18Var = new r18(context, null);
        this.a = r18Var;
        r18Var.setText(jh6.M0(2131750648, null));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(am.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435461);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(8192);
        editTextBoldCursor.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final zl6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                zl6 zl6Var = this.b;
                switch (b) {
                    case 0:
                        r18 r18Var2 = zl6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        r18Var2.b(f2, f2, true);
                        return;
                    default:
                        r18 r18Var3 = zl6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        r18Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
        r18Var.e(editTextBoldCursor);
        r18Var.addView(editTextBoldCursor, b1f.e(-1, -2, 48));
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final zl6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                zl6 zl6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        zl6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        zl6Var.h(null);
                        return true;
                }
            }
        });
        r18 r18Var2 = new r18(context, null);
        this.b = r18Var2;
        r18Var2.setText(jh6.M0(2131748759, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(am.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(8192);
        editTextBoldCursor2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
            public final zl6 b;

            {
                this.b = this;
            }

            @Override
            public final void onFocusChange(View view, boolean z) {
                byte b = r2;
                float f2 = 0.0f;
                zl6 zl6Var = this.b;
                switch (b) {
                    case 0:
                        r18 r18Var22 = zl6Var.a;
                        if (z) {
                            f2 = 1.0f;
                        }
                        r18Var22.b(f2, f2, true);
                        return;
                    default:
                        r18 r18Var3 = zl6Var.b;
                        if (z) {
                            f2 = 1.0f;
                        }
                        r18Var3.b(f2, f2, true);
                        return;
                }
            }
        });
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
        r18Var2.e(editTextBoldCursor2);
        r18Var2.addView(editTextBoldCursor2, b1f.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final zl6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b = r2;
                zl6 zl6Var = this.b;
                switch (b) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        zl6Var.d.requestFocus();
                        return true;
                    default:
                        if (i2 != 6 && i2 != 5) {
                            return false;
                        }
                        zl6Var.h(null);
                        return true;
                }
            }
        });
        boolean P1 = am.P1();
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean hasFocus2 = editTextBoldCursor2.hasFocus();
        frameLayout2.removeAllViews();
        if (P1) {
            LinearLayout linearLayout = new LinearLayout(nn6Var.getParentActivity());
            linearLayout.setOrientation(0);
            r18Var.setText(jh6.M0(2131750647, null));
            r18Var2.setText(jh6.M0(2131748758, null));
            linearLayout.addView(r18Var, b1f.m(1.0f, 0, -2, 0, 8, 0));
            linearLayout.addView(r18Var2, b1f.m(1.0f, 0, -2, 8, 0, 0));
            frameLayout2.addView(linearLayout);
            if (hasFocus) {
                editTextBoldCursor.requestFocus();
                am.H3(editTextBoldCursor);
            } else if (hasFocus2) {
                editTextBoldCursor2.requestFocus();
                am.H3(editTextBoldCursor2);
            }
        } else {
            r18Var.setText(jh6.M0(2131750648, null));
            r18Var2.setText(jh6.M0(2131748759, null));
            frameLayout2.addView(r18Var, b1f.d(-1, -2.0f, 48, 8.0f, 0.0f, 8.0f, 0.0f));
            frameLayout2.addView(r18Var2, b1f.d(-1, -2.0f, 48, 8.0f, 82.0f, 8.0f, 0.0f));
        }
        TextView textView3 = new TextView(context);
        this.x = textView3;
        textView3.setText(jh6.M0(2131752547, "CancelRegistration"));
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView3.setGravity(i | 1);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(am.M(2.0f), 1.0f);
        textView3.setPadding(0, am.M(24.0f), 0, 0);
        textView3.setVisibility(8);
        addView(textView3, b1f.t(-2, -2, (jh6.a0 ? 5 : 3) | 48, 0, 20, 0, 0));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final zl6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                zl6 zl6Var = this.b;
                switch (b) {
                    case 0:
                        lj1 lj1Var2 = zl6Var.n;
                        z99 z99Var2 = zl6Var.K;
                        lt5 lt5Var2 = zl6Var.N;
                        if (zl6Var.O != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        lt5Var2.n(z, new nk6(zl6Var, (byte) 1), new o1(zl6Var, (byte) 26), 0);
                        zl6Var.M = false;
                        lj1Var2.setAnimation(z99Var2);
                        z99Var2.I(0);
                        z99Var2.L(43);
                        lj1Var2.d();
                        return;
                    default:
                        if (zl6Var.Q.W.getTag() == null) {
                            zl6Var.c(false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        addView(frameLayout3, b1f.r(-1, -1, 83));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setMovementMethod(new wl((byte) 0));
        if (am.P1()) {
            f = 13.0f;
        } else {
            f = 14.0f;
        }
        textView4.setTextSize(1, f);
        textView4.setLineSpacing(am.M(2.0f), 1.0f);
        textView4.setGravity(16);
        frameLayout3.addView(textView4, b1f.d(-2, 56.0f, 83, 14.0f, 0.0f, 70.0f, 32.0f));
        op9.d(textView4);
        String M0 = jh6.M0(2131743769, "TermsOfServiceLogin");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new j41(this, (byte) 9), indexOf, lastIndexOf - 1, 33);
        }
        textView4.setText(spannableStringBuilder);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        am.f3(new ty5(this, photoSize2, photoSize, (byte) 26));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        nn6 nn6Var = this.Q;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nn6Var.getParentActivity());
            String M0 = jh6.M0(2131742425, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131754065, "AreYouSureRegistration");
            alertDialog$Builder.g(jh6.M0(2131744417, "Stop"), new tl6(this, (byte) 0));
            alertDialog$Builder.j(jh6.M0(2131751730, "Continue"), null);
            nn6Var.showDialog(ceVar);
            return false;
        }
        nn6Var.z1(true, true);
        this.J = false;
        this.I = null;
        return true;
    }

    @Override
    public final void d() {
        this.J = false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public vk8 getCloseIntoObject() {
        return null;
    }

    @Override
    public String getHeaderName() {
        return jh6.M0(2131742287, "YourName");
    }

    @Override
    public String getInitialSearchString() {
        return null;
    }

    @Override
    public final void h(String str) {
        TLRPC.TL_auth_signUp tL_auth_signUp;
        int i;
        if (this.J) {
            return;
        }
        nn6 nn6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = nn6Var.u0;
        if (tL_help_termsOfService != null && tL_help_termsOfService.popup) {
            p(true);
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor.length() == 0) {
            nn6.F1(this.a, true);
            return;
        }
        this.J = true;
        boolean z = this.H;
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        if (z) {
            TLRPC.TL_auth_firebasePnvSignUp tL_auth_firebasePnvSignUp = new TLRPC.TL_auth_firebasePnvSignUp();
            tL_auth_firebasePnvSignUp.first_name = editTextBoldCursor.getText().toString();
            tL_auth_firebasePnvSignUp.last_name = editTextBoldCursor2.getText().toString();
            tL_auth_signUp = tL_auth_firebasePnvSignUp;
        } else {
            TLRPC.TL_auth_signUp tL_auth_signUp2 = new TLRPC.TL_auth_signUp();
            tL_auth_signUp2.phone_code_hash = this.G;
            tL_auth_signUp2.phone_number = this.F;
            tL_auth_signUp2.first_name = editTextBoldCursor.getText().toString();
            tL_auth_signUp2.last_name = editTextBoldCursor2.getText().toString();
            tL_auth_signUp = tL_auth_signUp2;
        }
        nn6Var.C1(0, true);
        i = ((e) nn6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequestTyped(tL_auth_signUp, new sc((byte) 0), new qx4(this, (byte) 16), 10);
    }

    @Override
    public final void j() {
        TextView textView = this.y;
        if (textView != null) {
            if (this.Q.f) {
                textView.setAlpha(1.0f);
            } else {
                textView.setAlpha(0.0f);
                textView.animate().alpha(1.0f).setDuration(200L).setStartDelay(300L).setInterpolator(am.F).start();
            }
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.requestFocus();
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            am.H3(editTextBoldCursor);
        }
        am.g3(new nk6(this, (byte) 3), nn6.C0);
    }

    @Override
    public final void k(Bundle bundle) {
        byte[] decode;
        Bundle bundle2 = bundle.getBundle("registerview_params");
        this.I = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        try {
            String string = bundle.getString("terms");
            if (string != null && (decode = Base64.decode(string, 0)) != null) {
                SerializedData serializedData = new SerializedData(decode);
                this.Q.u0 = TLRPC.TL_help_termsOfService.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                serializedData.cleanup();
            }
        } catch (Exception e) {
            lf4.g(e, true);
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
        nn6 nn6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = nn6Var.u0;
        if (tL_help_termsOfService != null) {
            SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
            nn6Var.u0.serializeToStream(serializedData);
            bundle.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
            serializedData.cleanup();
        }
        Bundle bundle2 = this.I;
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
        this.F = bundle.getString("phoneFormated");
        this.G = bundle.getString("phoneHash");
        this.H = bundle.getBoolean("fromFirebasePhoneNumberVerification");
        this.I = bundle;
    }

    public final void n() {
        this.y.animate().alpha(0.0f).setDuration(150L).setStartDelay(0L).setInterpolator(am.G).start();
    }

    public final void o(boolean z) {
        lj1 lj1Var = this.n;
        if (lj1Var == null) {
            return;
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s = null;
        }
        mj1 mj1Var = this.r;
        if (z) {
            this.s = new AnimatorSet();
            lj1Var.setVisibility(0);
            AnimatorSet animatorSet2 = this.s;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(lj1Var, property, 1.0f), ObjectAnimator.ofFloat(mj1Var, property, 0.0f));
            this.s.setDuration(180L);
            this.s.addListener(new ax4(this, (byte) 21));
            this.s.start();
            return;
        }
        lj1Var.setAlpha(1.0f);
        lj1Var.setVisibility(0);
        mj1Var.setAlpha(0.0f);
        mj1Var.setVisibility(4);
    }

    public final void p(boolean z) {
        nn6 nn6Var = this.Q;
        if (nn6Var.u0 == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nn6Var.getParentActivity());
        String M0 = jh6.M0(2131743770, "TermsOfService");
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        if (z) {
            alertDialog$Builder.j(jh6.M0(2131754712, "Accept"), new tl6(this, (byte) 1));
            alertDialog$Builder.g(jh6.M0(2131751563, "Decline"), new tl6(this, (byte) 2));
        } else {
            alertDialog$Builder.j(jh6.M0(2131747489, "OK"), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nn6Var.u0.text);
        ca7.b(spannableStringBuilder, nn6Var.u0.entities, false, false, false, false, 0);
        ceVar.U = spannableStringBuilder;
        nn6Var.showDialog(ceVar);
    }

    @Override
    public final void updateColors() {
        this.f.invalidateSelf();
        int i = jwb.G6;
        this.E.setTextColor(jwb.x0(null, i, false));
        int i2 = jwb.D6;
        this.w.setTextColor(jwb.x0(null, i2, false));
        int x0 = jwb.x0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.c;
        editTextBoldCursor.setTextColor(x0);
        int i3 = jwb.l6;
        editTextBoldCursor.setCursorColor(jwb.x0(null, i3, false));
        int x02 = jwb.x0(null, i, false);
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        editTextBoldCursor2.setTextColor(x02);
        editTextBoldCursor2.setCursorColor(jwb.x0(null, i3, false));
        this.x.setTextColor(jwb.x0(null, jwb.q6, false));
        int x03 = jwb.x0(null, i2, false);
        TextView textView = this.y;
        textView.setTextColor(x03);
        textView.setLinkTextColor(jwb.x0(null, jwb.J6, false));
        this.a.f();
        this.b.f();
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void J(float f) {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void P(boolean z, boolean z2) {
    }
}
