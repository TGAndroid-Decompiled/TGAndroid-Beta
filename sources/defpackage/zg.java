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
import org.telegram.ui.Components.EditTextBoldCursor;
public final class zg implements te, dl3, eye, ResultCallback {
    public final byte a = 2;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public zg(int i, long j, mkb mkbVar, Runnable runnable) {
        this.b = i;
        this.c = j;
        this.d = mkbVar;
        this.e = runnable;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        vxe vxeVar = (vxe) this.d;
        ve2 ve2Var = (ve2) this.e;
        Pair pair = (Pair) obj;
        if (pair != null && ((Long) pair.first).longValue() == this.c) {
            Drawable drawable = ve2Var.b;
            if (drawable instanceof vk7) {
                vk7 vk7Var = (vk7) drawable;
                if (this.b >= 0) {
                    i = 100;
                } else {
                    i = -100;
                }
                vk7Var.v(i, vxe.f((Bitmap) pair.second));
                vk7Var.w(vxeVar.P);
            }
            vxeVar.invalidate();
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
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
                        s8d b2 = gg7.w1(i2).b2(Long.valueOf(j));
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
                            bfVar.dismiss();
                            return;
                        }
                        ?? tLMethod = new TLMethod();
                        tLMethod.first_name = obj3;
                        b2.first_name = obj3;
                        tLMethod.last_name = obj4;
                        b2.last_name = obj4;
                        s8d b22 = gg7.w1(i2).b2(Long.valueOf(zhf.h(i2).e()));
                        if (b22 != null) {
                            b22.first_name = tLMethod.first_name;
                            b22.last_name = tLMethod.last_name;
                        }
                        zhf.h(i2).u(true);
                        ws7.f(i2).k(49, new Object[0]);
                        ws7.f(i2).k(2, 1);
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new mf1((byte) 2));
                        ws7.e().k(302, 3, Long.valueOf(j));
                    } else {
                        long j2 = -j;
                        iqb O0 = gg7.w1(i2).O0(Long.valueOf(j2));
                        String obj5 = editText.getText().toString();
                        String str3 = O0.title;
                        if (str3 != null && str3.equals(obj5)) {
                            bfVar.dismiss();
                            return;
                        }
                        O0.title = obj5;
                        ws7.f(i2).k(2, 16);
                        gg7.w1(i2).A(j2, obj5, null);
                        ws7.e().k(302, 3, Long.valueOf(j));
                    }
                    bfVar.dismiss();
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                ?? tLMethod2 = new TLMethod();
                tLMethod2.bot = gg7.w1(i2).s1(j);
                tLMethod2.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new kx0(i2, (byte) 0), 66);
                ((mkb) obj2).show_in_side_menu = false;
                ws7.f(i2).k(309, new Object[0]);
                cw6.e0(i2).m2(cw6.i2 ? 1 : 0, j);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final void run() {
        pq6 pq6Var = (pq6) this.d;
        pq6Var.h1.set(((db3) pq6Var.f1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    @Override
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        boolean z3;
        Activity activity;
        String str;
        String str2;
        iqb iqbVar;
        s8d s8dVar;
        s8d s8dVar2;
        int i3;
        jl3 jl3Var2 = (jl3) this.d;
        final bnb bnbVar = (bnb) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((vi7) arrayList.get(0)).a;
        Activity parentActivity = jl3Var2.getParentActivity();
        final int i4 = this.b;
        final wu0 wu0Var = new wu0(l6fVar, jl3Var2, j, i4);
        if (parentActivity == null) {
            return true;
        }
        gg7 w1 = gg7.w1(i4);
        final long j2 = this.c;
        w1.b2(Long.valueOf(j2));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 >= 0) {
            s8d b2 = gg7.w1(i4).b2(Long.valueOf(j));
            str2 = iif.l(b2);
            z3 = true;
            if (b2.bot_verification_icon == bnbVar.icon) {
                bv0.a(parentActivity, i4, j2, j, bnbVar, wu0Var);
                return true;
            }
            activity = parentActivity;
            s8dVar = b2;
            iqbVar = null;
            s8dVar2 = b2;
        } else {
            z3 = true;
            activity = parentActivity;
            iqb O0 = gg7.w1(i4).O0(Long.valueOf(-j));
            if (O0 == null) {
                str = "";
            } else {
                str = O0.title;
            }
            str2 = str;
            if (O0.bot_verification_icon == bnbVar.icon) {
                bv0.a(activity, i4, j2, j, bnbVar, wu0Var);
                return true;
            }
            i4 = i4;
            iqbVar = O0;
            s8dVar = null;
            s8dVar2 = O0;
        }
        boolean z4 = z3;
        final sy0 j3 = qp8.j(activity, z4, z4 ? 1 : 0, null);
        LinearLayout n = of4.n(activity, z4 ? 1 : 0);
        s8d s8dVar3 = s8dVar;
        iqb iqbVar2 = iqbVar;
        n.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(8.0f));
        n.setClipChildren(false);
        n.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = pm.M(28.0f);
        int M2 = pm.M(28.0f);
        int i6 = ave.Li;
        ShapeDrawable a0 = ave.a0(M, M2, ave.v0(null, i6, false));
        xve M3 = bwe.M(i6);
        frameLayout.setBackground(a0);
        bwe.j(frameLayout, a0, M3, null, null);
        wf0 wf0Var = new wf0(activity);
        wf0Var.setRoundRadius(pm.M(28.0f));
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.n(s8dVar2);
        wf0Var.g(s8dVar2, nd0Var);
        frameLayout.addView(wf0Var, g2i.e(28, 28, 51));
        wf0 wf0Var2 = new wf0(activity);
        wf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(ave.v0(null, ave.t9, false), PorterDuff.Mode.SRC_IN));
        int i7 = 3;
        wf0Var2.setAnimatedEmojiDrawable(en.m(i4, bnbVar.icon, null, 3));
        frameLayout.addView(wf0Var2, g2i.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        kpa kpaVar = new kpa(activity);
        bwe.W(kpaVar, ave.d5, null);
        kpaVar.setTextSize(13);
        kpaVar.setEllipsizeByGradient(true);
        kpaVar.l(str2, false);
        kpaVar.setWidthWrapContent(true);
        frameLayout.addView(kpaVar, g2i.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        n.addView(frameLayout, g2i.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i8 = ave.A6;
        bwe.X(textView, i8, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (iif.v(s8dVar3)) {
            textView.setText(rf6.M0(2131752871, null));
        } else if (s8dVar3 != null) {
            textView.setText(rf6.M0(2131752864, null));
        } else if (gd2.V(iqbVar2)) {
            textView.setText(rf6.M0(2131752870, null));
        } else {
            textView.setText(rf6.M0(2131752866, null));
        }
        textView.setTypeface(pm.o());
        n.addView(textView, g2i.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        bwe.X(textView2, i8, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        ws7.i(textView2);
        textView2.setText(wx3.m(pm.X2(rf6.a0(null, null, 2131752865, str2)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        n.addView(textView2, g2i.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = gg7.w1(i4).r4.X2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final m08 m08Var = new m08(activity, null);
        m08Var.setForceForceUseCenter(true);
        m08Var.setText(rf6.M0(2131752869, null));
        m08Var.setLeftPadding(pm.M(2.0f));
        bwe.X(editTextBoldCursor, i8, null);
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        bwe.C(editTextBoldCursor, ave.fg, null);
        bwe.l(editTextBoldCursor, 36, ave.gg, null);
        if (rf6.a0) {
            i7 = 5;
        }
        editTextBoldCursor.setGravity(i7);
        editTextBoldCursor.setOnFocusChangeListener(new xu0(m08Var, editTextBoldCursor, (byte) 0));
        m08Var.e(editTextBoldCursor);
        m08Var.addView(editTextBoldCursor, g2i.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        n.addView(m08Var, g2i.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new tj());
        editTextBoldCursor.addTextChangedListener(new av0(editTextBoldCursor, f, m08Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = bnbVar.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(bnbVar.custom_description.text);
            if (!bnbVar.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!bnbVar.can_modify_custom_description) {
            m08Var.setVisibility(8);
        }
        if (bnbVar.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            bwe.X(textView3, ave.v6, null);
            textView3.setTextSize(1, 12.0f);
            if (i5 >= 0) {
                i3 = 2131752868;
            } else {
                i3 = 2131752867;
            }
            textView3.setText(rf6.M0(i3, null));
            textView3.setPadding(pm.M(14.0f), pm.M(7.0f), pm.M(14.0f), pm.M(27.0f));
            n.addView(textView3, g2i.c(-2.0f, -1));
        } else {
            n.addView(new View(activity), g2i.c(12.0f, -1));
        }
        final k61 k61Var = new k61(null, activity, true);
        k61Var.i(textView.getText(), false, true);
        n.addView(k61Var, g2i.o(-1, 48));
        j3.Q = n;
        k61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                k61 k61Var2 = k61.this;
                if (k61Var2.U) {
                    return;
                }
                bnb bnbVar2 = bnbVar;
                boolean z5 = bnbVar2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    m08 m08Var2 = m08Var;
                    m08Var2.a(1.0f);
                    pm.F3(-6.0f, m08Var2, null);
                    return;
                }
                k61Var2.setLoading(true);
                ?? tLMethod = new TLMethod();
                tLMethod.enabled = true;
                int i9 = i4;
                tLMethod.bot = gg7.w1(i9).s1(j2);
                tLMethod.peer = gg7.w1(i9).n1(j);
                if (bnbVar2.can_modify_custom_description) {
                    String obj = editTextBoldCursor2.getText().toString();
                    if (!TextUtils.isEmpty(obj)) {
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                        tLMethod.custom_description = tL_textWithEntities2;
                        tL_textWithEntities2.text = obj;
                    }
                } else {
                    tLMethod.custom_description = bnbVar2.custom_description;
                }
                ConnectionsManager.getInstance(i9).sendRequest(tLMethod, new wo0(k61Var2, j3, wu0Var, (byte) 6));
            }
        });
        j3.R0 = true;
        j3.S0 = true;
        j3.show();
        return true;
    }

    @Override
    public final boolean w(jl3 jl3Var) {
        return false;
    }

    @Override
    public final void onError(Throwable th) {
    }

    public zg(jl3 jl3Var, int i, long j, bnb bnbVar) {
        this.d = jl3Var;
        this.b = i;
        this.c = j;
        this.e = bnbVar;
    }

    public zg(pq6 pq6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = pq6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public zg(vxe vxeVar, long j, ve2 ve2Var, int i) {
        this.d = vxeVar;
        this.c = j;
        this.e = ve2Var;
        this.b = i;
    }

    public zg(EditText editText, long j, int i, EditText editText2) {
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    @Override
    public final void onError(jxb jxbVar) {
    }
}
