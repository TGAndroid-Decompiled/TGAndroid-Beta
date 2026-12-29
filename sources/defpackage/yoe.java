package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class yoe extends e implements ax7 {
    public String H;
    public lne I;
    public boolean J;
    public SpannableStringBuilder K;
    public final boolean L;
    public final xle M;
    public final wle N;
    public final TLRPC.TL_theme O;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public r7 c;
    public fje d;
    public fje e;
    public toe f;
    public nke h;
    public fje n;
    public ze r;
    public bm5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public yoe(xle xleVar, wle wleVar, boolean z) {
        super(null);
        TLRPC.TL_theme tL_theme;
        int i;
        this.M = xleVar;
        this.N = wleVar;
        if (wleVar != null) {
            tL_theme = wleVar.r;
        } else {
            tL_theme = xleVar.J;
        }
        this.O = tL_theme;
        if (wleVar != null) {
            i = wleVar.t;
        } else {
            i = xleVar.I;
        }
        this.currentAccount = i;
        this.L = z;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.dd));
        hashSet.add(Integer.valueOf(yle.xb));
        hashSet.add(Integer.valueOf(yle.wb));
        hashSet.add(Integer.valueOf(yle.vb));
        hashSet.add(Integer.valueOf(yle.ub));
        hashSet.add(Integer.valueOf(yle.nb));
        hashSet.add(Integer.valueOf(yle.mb));
        hashSet.add(Integer.valueOf(yle.qb));
        hashSet.add(Integer.valueOf(yle.pb));
        hashSet.add(Integer.valueOf(yle.ob));
        hashSet.add(Integer.valueOf(yle.lb));
        hashSet.add(Integer.valueOf(yle.na));
        hashSet.add(Integer.valueOf(yle.Oc));
        hashSet.add(Integer.valueOf(yle.la));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.q6));
        hashSet.add(Integer.valueOf(yle.z6));
        hashSet.add(Integer.valueOf(yle.j7));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.L;
        if (z) {
            aVar.setTitle(fj6.M0(2131747853, null));
        } else {
            aVar.setTitle(fj6.M0(2131751141, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 24));
        this.c = this.actionBar.y().d(1, fj6.M0(2131751277, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        ane.h(yle.U6, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new r52((byte) 25));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i2 = yle.X5;
        ane.h(i2, null, linearLayout4);
        linearLayout2.addView(this.x, euh.o(-1, -2));
        bm5 bm5Var = new bm5(context, 23);
        this.s = bm5Var;
        bm5Var.setText(fj6.M0(2131748839, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i3 = yle.B6;
        ane.D(editTextBoldCursor2, i3, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i4 = yle.A6;
        ane.X(editTextBoldCursor3, i4, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        EditTextBoldCursor editTextBoldCursor4 = this.b;
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor4.setGravity(i | 16);
        this.b.setBackgroundDrawable(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(128)});
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(fj6.M0(2131743591, null));
        ane.v(this.b, i4, null);
        this.b.setCursorSize(nm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, euh.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final yoe b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                r7 r7Var;
                byte b = r2;
                yoe yoeVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        nm.x1(yoeVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (r7Var = yoeVar.c) == null) {
                            return false;
                        }
                        r7Var.performClick();
                        return true;
                }
            }
        });
        this.x.addView(new xoe(context, (byte) 0), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, euh.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor5;
        editTextBoldCursor5.setText(getMessagesController().S2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        ane.D(this.w, i3, null);
        ane.X(this.w, i4, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, euh.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor6;
        editTextBoldCursor6.setTextSize(1, 18.0f);
        ane.D(this.a, i3, null);
        ane.X(this.a, i4, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(fj6.M0(2131745024, null));
        ane.v(this.a, i4, null);
        this.a.setCursorSize(nm.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, euh.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final yoe b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                r7 r7Var;
                byte b = r2;
                yoe yoeVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        nm.x1(yoeVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (r7Var = yoeVar.c) == null) {
                            return false;
                        }
                        r7Var.performClick();
                        return true;
                }
            }
        });
        this.a.addTextChangedListener(new i25(this, (byte) 27));
        if (z) {
            this.a.setOnFocusChangeListener(new lu0(this, (byte) 19));
        }
        fje fjeVar = new fje(context);
        this.e = fjeVar;
        int i5 = yle.V6;
        ane.Z(fjeVar, context, 2131231239, i5);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, euh.o(-1, -2));
        fje fjeVar2 = new fje(context);
        this.d = fjeVar2;
        fjeVar2.getTextView().setMovementMethod(new jm((byte) 3));
        ane.C(this.d.getTextView(), yle.E6, null);
        fje fjeVar3 = this.d;
        if (z) {
            fjeVar3.setText(nm.X2(fj6.M0(2131743600, null)));
        } else {
            SpannableStringBuilder X2 = nm.X2(fj6.M0(2131743559, null));
            this.K = X2;
            fjeVar3.setText(X2);
        }
        linearLayout2.addView(this.d, euh.o(-1, -2));
        fje fjeVar4 = this.d;
        if (z) {
            ane.Z(fjeVar4, context, 2131231238, i5);
            toe toeVar = new toe(context, this.parentLayout, 1);
            this.f = toeVar;
            linearLayout2.addView(toeVar, euh.o(-1, -2));
            nke nkeVar = new nke(context);
            this.h = nkeVar;
            qw9 L0 = yle.L0(true);
            wme M = ane.M(i2);
            wme M2 = ane.M(yle.c6);
            nkeVar.setBackground(L0);
            ane.j(nkeVar, L0, M, M2, null);
            this.h.b(fj6.M0(2131743214, null), false);
            linearLayout2.addView(this.h, euh.o(-1, -2));
            this.h.setOnClickListener(new hge(this, context, (byte) 4));
            fje fjeVar5 = new fje(context);
            this.n = fjeVar5;
            fjeVar5.setText(nm.X2(fj6.M0(2131743213, null)));
            ane.Z(this.n, context, 2131231239, i5);
            linearLayout2.addView(this.n, euh.o(-1, -2));
        } else {
            ane.Z(fjeVar4, context, 2131231239, i5);
        }
        TLRPC.TL_theme tL_theme = this.O;
        if (tL_theme != null) {
            this.J = true;
            this.b.setText(tL_theme.title);
            EditTextBoldCursor editTextBoldCursor7 = this.b;
            editTextBoldCursor7.setSelection(editTextBoldCursor7.length());
            this.a.setText(tL_theme.slug);
            EditTextBoldCursor editTextBoldCursor8 = this.a;
            editTextBoldCursor8.setSelection(editTextBoldCursor8.length());
            this.J = false;
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ze zeVar;
        ze zeVar2;
        int i3 = ex7.N2;
        wle wleVar = this.N;
        xle xleVar = this.M;
        if (i == i3) {
            xle xleVar2 = (xle) objArr[0];
            wle wleVar2 = (wle) objArr[1];
            if (xleVar2 == xleVar && wleVar2 == wleVar && (zeVar2 = this.r) != null) {
                try {
                    zeVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                yle.q(xleVar, true, false);
                finishFragment();
            }
        } else if (i == ex7.O2) {
            xle xleVar3 = (xle) objArr[0];
            wle wleVar3 = (wle) objArr[1];
            if (xleVar3 == xleVar && wleVar3 == wleVar && (zeVar = this.r) != null) {
                try {
                    zeVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                }
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.e6));
        arrayList.add(new cne(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f6));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Pc));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Qc));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Fd));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Lb));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Hd));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Nb));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Jd));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Ob));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Ld));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Qb));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Yd));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.dc));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Zd));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Yb));
        return arrayList;
    }

    public final boolean h0(String str, boolean z) {
        lne lneVar = this.I;
        if (lneVar != null) {
            nm.r(lneVar);
            this.I = null;
            this.H = null;
            if (this.y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            }
        }
        if (str != null) {
            if (!str.startsWith("_") && !str.endsWith("_")) {
                for (int i = 0; i < str.length(); i++) {
                    char charAt = str.charAt(i);
                    if (i == 0 && charAt >= '0' && charAt <= '9') {
                        if (z) {
                            qk.r0(this, fj6.M0(2131743605, null), fj6.M0(2131745025, null), null);
                            return false;
                        }
                        n0(yle.j7, fj6.M0(2131745025, null));
                        return false;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        if (z) {
                            qk.r0(this, fj6.M0(2131743605, null), fj6.M0(2131745028, null), null);
                            return false;
                        }
                        n0(yle.j7, fj6.M0(2131745028, null));
                        return false;
                    }
                }
            } else {
                n0(yle.j7, fj6.M0(2131745028, null));
                return false;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 64) {
                if (z) {
                    qk.r0(this, fj6.M0(2131743605, null), fj6.M0(2131745027, null), null);
                    return false;
                }
                n0(yle.j7, fj6.M0(2131745027, null));
                return false;
            }
            if (!z) {
                TLRPC.TL_theme tL_theme = this.O;
                if (str.equals((tL_theme == null || (r11 = tL_theme.slug) == null) ? "" : "")) {
                    n0(yle.q6, fj6.a0("SetUrlAvailable", null, 2131745031, str));
                    return true;
                }
                n0(yle.z6, fj6.M0(2131745030, null));
                this.H = str;
                lne lneVar2 = new lne(this, str, (byte) 2);
                this.I = lneVar2;
                nm.i3(lneVar2, 300L);
            }
            return true;
        } else if (z) {
            qk.r0(this, fj6.M0(2131743605, null), fj6.M0(2131745026, null), null);
            return false;
        } else {
            n0(yle.j7, fj6.M0(2131745026, null));
            return false;
        }
    }

    public final void i0(String str) {
        ?? tLMethod = new TLMethod();
        tLMethod.slug = str;
        tLMethod.title = "";
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new sua(this, str, (byte) 18), 2);
    }

    public final void j0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            ug4.g(e, true);
        }
        yle.I1(this.M, this.N, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    public final void k0(TLRPC.TL_error tL_error, hqd hqdVar) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            ug4.g(e, true);
        }
        qk.c0(this.currentAccount, tL_error, this, hqdVar, new Object[0]);
    }

    public final void l0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void m0() {
        if (!h0(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            qk.r0(this, fj6.M0(2131743605, null), fj6.M0(2131743592, null), null);
            return;
        }
        boolean z = this.L;
        TLRPC.TL_theme tL_theme = this.O;
        if (z) {
            String str = tL_theme.title;
            ze zeVar = new ze(3, null, getParentActivity());
            this.r = zeVar;
            zeVar.setOnCancelListener(new Object());
            this.r.show();
            String obj = this.b.getText().toString();
            tL_theme.title = obj;
            xle xleVar = this.M;
            xleVar.a = obj;
            xleVar.J.slug = this.a.getText().toString();
            yle.w1(xleVar, true, true, true);
            return;
        }
        String str2 = tL_theme.slug;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        String str4 = tL_theme.title;
        if (str4 != null) {
            str3 = str4;
        }
        String obj2 = this.a.getText().toString();
        String obj3 = this.b.getText().toString();
        if (str2.equals(obj2) && str3.equals(obj3)) {
            finishFragment();
            return;
        }
        this.r = new ze(3, null, getParentActivity());
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLObject.id = tL_theme.id;
        tLObject.access_hash = tL_theme.access_hash;
        tLMethod.theme = tLObject;
        tLMethod.format = "android";
        tLMethod.slug = obj2;
        tLMethod.title = obj3;
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new sua(this, tLMethod, (byte) 19), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new xu0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void n0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        fje fjeVar = this.e;
        boolean z = this.L;
        if (isEmpty) {
            fjeVar.setVisibility(8);
            fje fjeVar2 = this.d;
            if (z) {
                ane.Z(fjeVar2, getParentActivity(), 2131231238, yle.V6);
                return;
            } else {
                ane.Z(fjeVar2, getParentActivity(), 2131231239, yle.V6);
                return;
            }
        }
        fjeVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        fje fjeVar3 = this.d;
        if (z) {
            ane.Z(fjeVar3, getParentActivity(), 2131231240, yle.V6);
        } else {
            fjeVar3.setBackgroundDrawable(null);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ex7.N2);
        getNotificationCenter().b(this, ex7.O2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ex7.N2);
        getNotificationCenter().n(this, ex7.O2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!mk7.g1().getBoolean("view_animations", true) && this.L) {
            this.a.requestFocus();
            nm.J3(this.a);
        }
        nm.a3(getParentActivity(), this.classGuid);
        nm.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                ane.l(editTextBoldCursor, 30, yle.A6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                ane.l(editTextBoldCursor2, 30, yle.A6, null);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !this.L) {
            this.a.requestFocus();
            nm.J3(this.a);
        }
    }
}
