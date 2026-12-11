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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class zf implements ud, ul3, szb, ResultCallback {
    public final byte a = 2;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public zf(int i, long j, TLRPC.TL_attachMenuBot tL_attachMenuBot, Runnable runnable) {
        this.b = i;
        this.c = j;
        this.d = tL_attachMenuBot;
        this.e = runnable;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        jzb jzbVar = (jzb) this.d;
        lg2 lg2Var = (lg2) this.e;
        Pair pair = (Pair) obj;
        if (pair != null && ((Long) pair.first).longValue() == this.c) {
            Drawable drawable = lg2Var.b;
            if (drawable instanceof xm7) {
                xm7 xm7Var = (xm7) drawable;
                if (this.b >= 0) {
                    i = 100;
                } else {
                    i = -100;
                }
                xm7Var.u(i, jzb.f((Bitmap) pair.second));
                xm7Var.v(jzbVar.M);
            }
            jzbVar.invalidate();
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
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
                        TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(j));
                        String obj3 = editText.getText().toString();
                        String obj4 = editText2.getText().toString();
                        String str = X1.first_name;
                        String str2 = X1.last_name;
                        if (str == null) {
                            str = "";
                        }
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (str.equals(obj3) && str2.equals(obj4)) {
                            ceVar.dismiss();
                            return;
                        }
                        TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                        updateprofile.flags = 3;
                        updateprofile.first_name = obj3;
                        X1.first_name = obj3;
                        updateprofile.last_name = obj4;
                        X1.last_name = obj4;
                        TLRPC.User X12 = li7.s1(i2).X1(Long.valueOf(djc.h(i2).e()));
                        if (X12 != null) {
                            X12.first_name = updateprofile.first_name;
                            X12.last_name = updateprofile.last_name;
                        }
                        djc.h(i2).u(true);
                        ru7.f(i2).k(49, new Object[0]);
                        ru7.f(i2).k(2, 1);
                        ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new vg2((byte) 0));
                        ru7.e().k(298, 3, Long.valueOf(j));
                    } else {
                        long j2 = -j;
                        TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(j2));
                        String obj5 = editText.getText().toString();
                        String str3 = M0.title;
                        if (str3 != null && str3.equals(obj5)) {
                            ceVar.dismiss();
                            return;
                        }
                        M0.title = obj5;
                        ru7.f(i2).k(2, 16);
                        li7.s1(i2).A(j2, obj5, null);
                        ru7.e().k(298, 3, Long.valueOf(j));
                    }
                    ceVar.dismiss();
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                tL_messages_toggleBotInAttachMenu.bot = li7.s1(i2).o1(j);
                tL_messages_toggleBotInAttachMenu.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new nx0(i2, (byte) 0), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                ru7.f(i2).k(305, new Object[0]);
                rx6.d0(i2).l2(rx6.f2 ? 1 : 0, j);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final void run() {
        fs6 fs6Var = (fs6) this.d;
        fs6Var.e1.set(((qc3) fs6Var.c1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    @Override
    public final boolean t(am3 am3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z7c z7cVar) {
        boolean z3;
        Activity activity;
        String str;
        String str2;
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.User user2;
        int i3;
        am3 am3Var2 = (am3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((yk7) arrayList.get(0)).a;
        Activity parentActivity = am3Var2.getParentActivity();
        final int i4 = this.b;
        final zu0 zu0Var = new zu0(z7cVar, am3Var2, j, i4);
        if (parentActivity == null) {
            return true;
        }
        li7 s1 = li7.s1(i4);
        final long j2 = this.c;
        s1.X1(Long.valueOf(j2));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 >= 0) {
            TLRPC.User X1 = li7.s1(i4).X1(Long.valueOf(j));
            str2 = rjc.l(X1);
            z3 = true;
            if (X1.bot_verification_icon == botVerifierSettings.icon) {
                ev0.a(parentActivity, i4, j2, j, botVerifierSettings, zu0Var);
                return true;
            }
            activity = parentActivity;
            user = X1;
            chat = null;
            user2 = X1;
        } else {
            z3 = true;
            activity = parentActivity;
            TLRPC.Chat M0 = li7.s1(i4).M0(Long.valueOf(-j));
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            str2 = str;
            if (M0.bot_verification_icon == botVerifierSettings.icon) {
                ev0.a(activity, i4, j2, j, botVerifierSettings, zu0Var);
                return true;
            }
            i4 = i4;
            chat = M0;
            user = null;
            user2 = M0;
        }
        boolean z4 = z3;
        final vy0 i6 = zr8.i(activity, z4, z4 ? 1 : 0, null);
        LinearLayout l = ku2.l(activity, z4 ? 1 : 0);
        TLRPC.User user3 = user;
        TLRPC.Chat chat2 = chat;
        l.setPadding(am.M(16.0f), am.M(20.0f), am.M(16.0f), am.M(8.0f));
        l.setClipChildren(false);
        l.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = am.M(28.0f);
        int M2 = am.M(28.0f);
        int i7 = jwb.Ri;
        ShapeDrawable c0 = jwb.c0(M, M2, jwb.x0(null, i7, false));
        dxb M3 = hxb.M(i7);
        frameLayout.setBackground(c0);
        hxb.j(frameLayout, c0, M3, null, null);
        lf0 lf0Var = new lf0(activity);
        lf0Var.setRoundRadius(am.M(28.0f));
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.k(user2);
        lf0Var.g(user2, zc0Var);
        frameLayout.addView(lf0Var, b1f.e(28, 28, 51));
        lf0 lf0Var2 = new lf0(activity);
        lf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(jwb.x0(null, jwb.z9, false), PorterDuff.Mode.SRC_IN));
        int i8 = 3;
        lf0Var2.setAnimatedEmojiDrawable(pm.m(i4, botVerifierSettings.icon, null, 3));
        frameLayout.addView(lf0Var2, b1f.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        kua kuaVar = new kua(activity);
        hxb.W(kuaVar, jwb.j5, null);
        kuaVar.setTextSize(13);
        kuaVar.setEllipsizeByGradient(true);
        kuaVar.l(str2, false);
        kuaVar.setWidthWrapContent(true);
        frameLayout.addView(kuaVar, b1f.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        l.addView(frameLayout, b1f.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i9 = jwb.G6;
        hxb.X(textView, i9, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (rjc.v(user3)) {
            textView.setText(jh6.M0(2131752903, null));
        } else if (user3 != null) {
            textView.setText(jh6.M0(2131752896, null));
        } else if (ve2.V(chat2)) {
            textView.setText(jh6.M0(2131752902, null));
        } else {
            textView.setText(jh6.M0(2131752898, null));
        }
        textView.setTypeface(am.o());
        l.addView(textView, b1f.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        hxb.X(textView2, i9, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        ru7.i(textView2);
        textView2.setText(ay3.m(am.V2(jh6.a0(null, null, 2131752897, str2)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        l.addView(textView2, b1f.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = li7.s1(i4).n4.P2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final r18 r18Var = new r18(activity, null);
        r18Var.setForceForceUseCenter(true);
        r18Var.setText(jh6.M0(2131752901, null));
        r18Var.setLeftPadding(am.M(2.0f));
        hxb.X(editTextBoldCursor, i9, null);
        editTextBoldCursor.setCursorSize(am.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        hxb.C(editTextBoldCursor, jwb.lg, null);
        hxb.l(editTextBoldCursor, 36, jwb.mg, null);
        if (jh6.a0) {
            i8 = 5;
        }
        editTextBoldCursor.setGravity(i8);
        editTextBoldCursor.setOnFocusChangeListener(new av0(r18Var, editTextBoldCursor, (byte) 0));
        r18Var.e(editTextBoldCursor);
        r18Var.addView(editTextBoldCursor, b1f.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        l.addView(r18Var, b1f.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new zi());
        editTextBoldCursor.addTextChangedListener(new dv0(editTextBoldCursor, f, r18Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            r18Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            hxb.X(textView3, jwb.B6, null);
            textView3.setTextSize(1, 12.0f);
            if (i5 >= 0) {
                i3 = 2131752900;
            } else {
                i3 = 2131752899;
            }
            textView3.setText(jh6.M0(i3, null));
            textView3.setPadding(am.M(14.0f), am.M(7.0f), am.M(14.0f), am.M(27.0f));
            l.addView(textView3, b1f.c(-2.0f, -1));
        } else {
            l.addView(new View(activity), b1f.c(12.0f, -1));
        }
        final l61 l61Var = new l61(null, activity, true);
        l61Var.i(textView.getText(), false, true);
        l.addView(l61Var, b1f.o(-1, 48));
        i6.N = l;
        l61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                l61 l61Var2 = l61.this;
                if (l61Var2.R) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    r18 r18Var2 = r18Var;
                    r18Var2.a(1.0f);
                    am.D3(-6.0f, r18Var2, null);
                    return;
                }
                l61Var2.setLoading(true);
                TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                setcustomverification.enabled = true;
                setcustomverification.flags |= 1;
                int i10 = i4;
                setcustomverification.bot = li7.s1(i10).o1(j2);
                setcustomverification.peer = li7.s1(i10).j1(j);
                if (botVerifierSettings2.can_modify_custom_description) {
                    String obj = editTextBoldCursor2.getText().toString();
                    if (!TextUtils.isEmpty(obj)) {
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                        setcustomverification.custom_description = tL_textWithEntities2;
                        tL_textWithEntities2.text = obj;
                    }
                } else {
                    setcustomverification.custom_description = botVerifierSettings2.custom_description;
                }
                ConnectionsManager.getInstance(i10).sendRequest(setcustomverification, new oo0(l61Var2, i6, zu0Var, (byte) 6));
            }
        });
        i6.O0 = true;
        i6.P0 = true;
        i6.show();
        return true;
    }

    @Override
    public final boolean u(am3 am3Var) {
        return false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public zf(am3 am3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = am3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public zf(fs6 fs6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = fs6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public zf(jzb jzbVar, long j, lg2 lg2Var, int i) {
        this.d = jzbVar;
        this.c = j;
        this.e = lg2Var;
        this.b = i;
    }

    public zf(EditText editText, long j, int i, EditText editText2) {
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
