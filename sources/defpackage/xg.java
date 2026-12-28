package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class xg implements re, tm3, kme, ResultCallback {
    public final byte a = 2;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public xg(int i, long j, ppb ppbVar, Runnable runnable) {
        this.b = i;
        this.c = j;
        this.d = ppbVar;
        this.e = runnable;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        bme bmeVar = (bme) this.d;
        gg2 gg2Var = (gg2) this.e;
        Pair pair = (Pair) obj;
        if (pair != null && ((Long) pair.first).longValue() == this.c) {
            Drawable drawable = gg2Var.b;
            if (drawable instanceof wn7) {
                wn7 wn7Var = (wn7) drawable;
                if (this.b >= 0) {
                    i = 100;
                } else {
                    i = -100;
                }
                wn7Var.v(i, bme.f((Bitmap) pair.second));
                wn7Var.w(bmeVar.P);
            }
            bmeVar.invalidate();
        }
    }

    @Override
    public final void run() {
        ft6 ft6Var = (ft6) this.d;
        ft6Var.h1.set(((rc3) ft6Var.f1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    @Override
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
        boolean z3;
        Activity activity;
        String str;
        String str2;
        tub tubVar;
        qzc qzcVar;
        qzc qzcVar2;
        int i3;
        zm3 zm3Var2 = (zm3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((wl7) arrayList.get(0)).a;
        Activity parentActivity = zm3Var2.getParentActivity();
        final int i4 = this.b;
        final hv0 hv0Var = new hv0(uueVar, zm3Var2, j, i4);
        if (parentActivity == null) {
            return true;
        }
        gj7 w1 = gj7.w1(i4);
        final long j2 = this.c;
        w1.b2(Long.valueOf(j2));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 >= 0) {
            qzc b2 = gj7.w1(i4).b2(Long.valueOf(j));
            str2 = n6f.l(b2);
            z3 = true;
            if (b2.bot_verification_icon == botVerifierSettings.icon) {
                mv0.a(parentActivity, i4, j2, j, botVerifierSettings, hv0Var);
                return true;
            }
            activity = parentActivity;
            qzcVar = b2;
            tubVar = null;
            qzcVar2 = b2;
        } else {
            z3 = true;
            activity = parentActivity;
            tub O0 = gj7.w1(i4).O0(Long.valueOf(-j));
            if (O0 == null) {
                str = "";
            } else {
                str = O0.title;
            }
            str2 = str;
            if (O0.bot_verification_icon == botVerifierSettings.icon) {
                mv0.a(activity, i4, j2, j, botVerifierSettings, hv0Var);
                return true;
            }
            i4 = i4;
            tubVar = O0;
            qzcVar = null;
            qzcVar2 = O0;
        }
        boolean z4 = z3;
        final dz0 j3 = vs8.j(activity, z4, z4 ? 1 : 0, null);
        LinearLayout m = rh4.m(activity, z4 ? 1 : 0);
        qzc qzcVar3 = qzcVar;
        tub tubVar2 = tubVar;
        m.setPadding(nm.M(16.0f), nm.M(20.0f), nm.M(16.0f), nm.M(8.0f));
        m.setClipChildren(false);
        m.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = nm.M(28.0f);
        int M2 = nm.M(28.0f);
        int i6 = aje.Li;
        ShapeDrawable a0 = aje.a0(M, M2, aje.v0(null, i6, false));
        yje M3 = cke.M(i6);
        frameLayout.setBackground(a0);
        cke.j(frameLayout, a0, M3, null, null);
        cg0 cg0Var = new cg0(activity);
        cg0Var.setRoundRadius(nm.M(28.0f));
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.n(qzcVar2);
        cg0Var.g(qzcVar2, sd0Var);
        frameLayout.addView(cg0Var, nqh.e(28, 28, 51));
        cg0 cg0Var2 = new cg0(activity);
        cg0Var2.setEmojiColorFilter(new PorterDuffColorFilter(aje.v0(null, aje.t9, false), PorterDuff.Mode.SRC_IN));
        int i7 = 3;
        cg0Var2.setAnimatedEmojiDrawable(cn.m(i4, botVerifierSettings.icon, null, 3));
        frameLayout.addView(cg0Var2, nqh.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        hua huaVar = new hua(activity);
        cke.W(huaVar, aje.d5, null);
        huaVar.setTextSize(13);
        huaVar.setEllipsizeByGradient(true);
        huaVar.l(str2, false);
        huaVar.setWidthWrapContent(true);
        frameLayout.addView(huaVar, nqh.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        m.addView(frameLayout, nqh.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i8 = aje.A6;
        cke.X(textView, i8, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (n6f.v(qzcVar3)) {
            textView.setText(ki6.M0(2131752871, null));
        } else if (qzcVar3 != null) {
            textView.setText(ki6.M0(2131752864, null));
        } else if (pe2.V(tubVar2)) {
            textView.setText(ki6.M0(2131752870, null));
        } else {
            textView.setText(ki6.M0(2131752866, null));
        }
        textView.setTypeface(nm.o());
        m.addView(textView, nqh.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        cke.X(textView2, i8, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        yv7.i(textView2);
        textView2.setText(nz3.m(nm.X2(ki6.a0(null, null, 2131752865, str2)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        m.addView(textView2, nqh.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = gj7.w1(i4).r4.V2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final f38 f38Var = new f38(activity, null);
        f38Var.setForceForceUseCenter(true);
        f38Var.setText(ki6.M0(2131752869, null));
        f38Var.setLeftPadding(nm.M(2.0f));
        cke.X(editTextBoldCursor, i8, null);
        editTextBoldCursor.setCursorSize(nm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        cke.C(editTextBoldCursor, aje.fg, null);
        cke.l(editTextBoldCursor, 36, aje.gg, null);
        if (ki6.a0) {
            i7 = 5;
        }
        editTextBoldCursor.setGravity(i7);
        editTextBoldCursor.setOnFocusChangeListener(new iv0(f38Var, editTextBoldCursor, (byte) 0));
        f38Var.e(editTextBoldCursor);
        f38Var.addView(editTextBoldCursor, nqh.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        m.addView(f38Var, nqh.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new rj());
        editTextBoldCursor.addTextChangedListener(new lv0(editTextBoldCursor, f, f38Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            f38Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            cke.X(textView3, aje.v6, null);
            textView3.setTextSize(1, 12.0f);
            if (i5 >= 0) {
                i3 = 2131752868;
            } else {
                i3 = 2131752867;
            }
            textView3.setText(ki6.M0(i3, null));
            textView3.setPadding(nm.M(14.0f), nm.M(7.0f), nm.M(14.0f), nm.M(27.0f));
            m.addView(textView3, nqh.c(-2.0f, -1));
        } else {
            m.addView(new View(activity), nqh.c(12.0f, -1));
        }
        final v61 v61Var = new v61(null, activity, true);
        v61Var.i(textView.getText(), false, true);
        m.addView(v61Var, nqh.o(-1, 48));
        j3.Q = m;
        v61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                v61 v61Var2 = v61.this;
                if (v61Var2.U) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    f38 f38Var2 = f38Var;
                    f38Var2.a(1.0f);
                    nm.F3(-6.0f, f38Var2, null);
                    return;
                }
                v61Var2.setLoading(true);
                ?? tLMethod = new TLMethod();
                tLMethod.enabled = true;
                int i9 = i4;
                tLMethod.bot = gj7.w1(i9).s1(j2);
                tLMethod.peer = gj7.w1(i9).n1(j);
                if (botVerifierSettings2.can_modify_custom_description) {
                    String obj = editTextBoldCursor2.getText().toString();
                    if (!TextUtils.isEmpty(obj)) {
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                        tLMethod.custom_description = tL_textWithEntities2;
                        tL_textWithEntities2.text = obj;
                    }
                } else {
                    tLMethod.custom_description = botVerifierSettings2.custom_description;
                }
                ConnectionsManager.getInstance(i9).sendRequest(tLMethod, new dp0(v61Var2, j3, hv0Var, (byte) 6));
            }
        });
        j3.R0 = true;
        j3.S0 = true;
        j3.show();
        return true;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj2;
                EditText editText2 = (EditText) obj;
                if (editText.getText() != null) {
                    if (j > 0) {
                        qzc b2 = gj7.w1(i2).b2(Long.valueOf(j));
                        String obj3 = editText.getText().toString();
                        String obj4 = editText2.getText().toString();
                        String str = b2.first_name;
                        String str2 = b2.last_name;
                        if (str == null) {
                            str = "";
                        }
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (str.equals(obj3) && str2.equals(obj4)) {
                            zeVar.dismiss();
                            return;
                        }
                        ?? tLMethod = new TLMethod();
                        tLMethod.first_name = obj3;
                        b2.first_name = obj3;
                        tLMethod.last_name = obj4;
                        b2.last_name = obj4;
                        qzc b22 = gj7.w1(i2).b2(Long.valueOf(b6f.h(i2).e()));
                        if (b22 != null) {
                            b22.first_name = tLMethod.first_name;
                            b22.last_name = tLMethod.last_name;
                        }
                        b6f.h(i2).u(true);
                        yv7.f(i2).k(49, new Object[0]);
                        yv7.f(i2).k(2, 1);
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new ag1((byte) 2));
                        yv7.e().k(302, 3, Long.valueOf(j));
                    } else {
                        long j2 = -j;
                        tub O0 = gj7.w1(i2).O0(Long.valueOf(j2));
                        String obj5 = editText.getText().toString();
                        String str3 = O0.title;
                        if (str3 != null && str3.equals(obj5)) {
                            zeVar.dismiss();
                            return;
                        }
                        O0.title = obj5;
                        yv7.f(i2).k(2, 16);
                        gj7.w1(i2).A(j2, obj5, null);
                        yv7.e().k(302, 3, Long.valueOf(j));
                    }
                    zeVar.dismiss();
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                ?? tLMethod2 = new TLMethod();
                tLMethod2.bot = gj7.w1(i2).s1(j);
                tLMethod2.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new vx0(i2, (byte) 0), 66);
                ((ppb) obj2).show_in_side_menu = false;
                yv7.f(i2).k(309, new Object[0]);
                sy6.e0(i2).m2(sy6.i2 ? 1 : 0, j);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean w(zm3 zm3Var) {
        return false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public xg(zm3 zm3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = zm3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public xg(ft6 ft6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = ft6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public xg(bme bmeVar, long j, gg2 gg2Var, int i) {
        this.d = bmeVar;
        this.c = j;
        this.e = gg2Var;
        this.b = i;
    }

    public xg(EditText editText, long j, int i, EditText editText2) {
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
