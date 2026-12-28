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
public final class zle extends e implements uv7 {
    public String H;
    public oeb I;
    public boolean J;
    public SpannableStringBuilder K;
    public final boolean L;
    public final zie M;
    public final yie N;
    public final TLRPC.TL_theme O;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public r7 c;
    public jge d;
    public jge e;
    public ule f;
    public rhe h;
    public jge n;
    public ze r;
    public zl5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public zle(zie zieVar, yie yieVar, boolean z) {
        super(null);
        TLRPC.TL_theme tL_theme;
        int i;
        this.M = zieVar;
        this.N = yieVar;
        if (yieVar != null) {
            tL_theme = yieVar.r;
        } else {
            tL_theme = zieVar.J;
        }
        this.O = tL_theme;
        if (yieVar != null) {
            i = yieVar.t;
        } else {
            i = zieVar.I;
        }
        this.currentAccount = i;
        this.L = z;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.dd));
        hashSet.add(Integer.valueOf(aje.xb));
        hashSet.add(Integer.valueOf(aje.wb));
        hashSet.add(Integer.valueOf(aje.vb));
        hashSet.add(Integer.valueOf(aje.ub));
        hashSet.add(Integer.valueOf(aje.nb));
        hashSet.add(Integer.valueOf(aje.mb));
        hashSet.add(Integer.valueOf(aje.qb));
        hashSet.add(Integer.valueOf(aje.pb));
        hashSet.add(Integer.valueOf(aje.ob));
        hashSet.add(Integer.valueOf(aje.lb));
        hashSet.add(Integer.valueOf(aje.na));
        hashSet.add(Integer.valueOf(aje.Oc));
        hashSet.add(Integer.valueOf(aje.la));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.q6));
        hashSet.add(Integer.valueOf(aje.z6));
        hashSet.add(Integer.valueOf(aje.j7));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.L;
        if (z) {
            aVar.setTitle(ki6.M0(2131747886, null));
        } else {
            aVar.setTitle(ki6.M0(2131751141, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 23));
        this.c = this.actionBar.y().d(1, ki6.M0(2131751277, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        cke.h(aje.U6, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new q52((byte) 25));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i2 = aje.X5;
        cke.h(i2, null, linearLayout4);
        linearLayout2.addView(this.x, nqh.o(-1, -2));
        zl5 zl5Var = new zl5(context, 23);
        this.s = zl5Var;
        zl5Var.setText(ki6.M0(2131748839, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i3 = aje.B6;
        cke.D(editTextBoldCursor2, i3, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i4 = aje.A6;
        cke.X(editTextBoldCursor3, i4, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        EditTextBoldCursor editTextBoldCursor4 = this.b;
        if (ki6.a0) {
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
        this.b.setHint(ki6.M0(2131743625, null));
        cke.v(this.b, i4, null);
        this.b.setCursorSize(nm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, nqh.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final zle b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                r7 r7Var;
                byte b = r2;
                zle zleVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        nm.x1(zleVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (r7Var = zleVar.c) == null) {
                            return false;
                        }
                        r7Var.performClick();
                        return true;
                }
            }
        });
        this.x.addView(new yle(context, (byte) 0), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, nqh.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor5;
        editTextBoldCursor5.setText(getMessagesController().S2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        cke.D(this.w, i3, null);
        cke.X(this.w, i4, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, nqh.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor6;
        editTextBoldCursor6.setTextSize(1, 18.0f);
        cke.D(this.a, i3, null);
        cke.X(this.a, i4, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(ki6.M0(2131745057, null));
        cke.v(this.a, i4, null);
        this.a.setCursorSize(nm.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, nqh.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final zle b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                r7 r7Var;
                byte b = r2;
                zle zleVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        nm.x1(zleVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (r7Var = zleVar.c) == null) {
                            return false;
                        }
                        r7Var.performClick();
                        return true;
                }
            }
        });
        this.a.addTextChangedListener(new h25(this, (byte) 27));
        if (z) {
            this.a.setOnFocusChangeListener(new lu0(this, (byte) 19));
        }
        jge jgeVar = new jge(context);
        this.e = jgeVar;
        int i5 = aje.V6;
        cke.Z(jgeVar, context, 2131231239, i5);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, nqh.o(-1, -2));
        jge jgeVar2 = new jge(context);
        this.d = jgeVar2;
        jgeVar2.getTextView().setMovementMethod(new jm((byte) 3));
        cke.C(this.d.getTextView(), aje.E6, null);
        jge jgeVar3 = this.d;
        if (z) {
            jgeVar3.setText(nm.X2(ki6.M0(2131743634, null)));
        } else {
            SpannableStringBuilder X2 = nm.X2(ki6.M0(2131743593, null));
            this.K = X2;
            jgeVar3.setText(X2);
        }
        linearLayout2.addView(this.d, nqh.o(-1, -2));
        jge jgeVar4 = this.d;
        if (z) {
            cke.Z(jgeVar4, context, 2131231238, i5);
            ule uleVar = new ule(context, this.parentLayout, 1);
            this.f = uleVar;
            linearLayout2.addView(uleVar, nqh.o(-1, -2));
            rhe rheVar = new rhe(context);
            this.h = rheVar;
            wu9 L0 = aje.L0(true);
            yje M = cke.M(i2);
            yje M2 = cke.M(aje.c6);
            rheVar.setBackground(L0);
            cke.j(rheVar, L0, M, M2, null);
            this.h.b(ki6.M0(2131743248, null), false);
            linearLayout2.addView(this.h, nqh.o(-1, -2));
            this.h.setOnClickListener(new lde(this, context, (byte) 4));
            jge jgeVar5 = new jge(context);
            this.n = jgeVar5;
            jgeVar5.setText(nm.X2(ki6.M0(2131743247, null)));
            cke.Z(this.n, context, 2131231239, i5);
            linearLayout2.addView(this.n, nqh.o(-1, -2));
        } else {
            cke.Z(jgeVar4, context, 2131231239, i5);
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
        int i3 = yv7.N2;
        yie yieVar = this.N;
        zie zieVar = this.M;
        if (i == i3) {
            zie zieVar2 = (zie) objArr[0];
            yie yieVar2 = (yie) objArr[1];
            if (zieVar2 == zieVar && yieVar2 == yieVar && (zeVar2 = this.r) != null) {
                try {
                    zeVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                aje.q(zieVar, true, false);
                finishFragment();
            }
        } else if (i == yv7.O2) {
            zie zieVar3 = (zie) objArr[0];
            yie yieVar3 = (yie) objArr[1];
            if (zieVar3 == zieVar && yieVar3 == yieVar && (zeVar = this.r) != null) {
                try {
                    zeVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.e6));
        arrayList.add(new eke(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f6));
        arrayList.add(new eke(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Pc));
        arrayList.add(new eke(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Qc));
        arrayList.add(new eke(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Fd));
        arrayList.add(new eke(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Lb));
        arrayList.add(new eke(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Hd));
        arrayList.add(new eke(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Nb));
        arrayList.add(new eke(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Jd));
        arrayList.add(new eke(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Ob));
        arrayList.add(new eke(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Ld));
        arrayList.add(new eke(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Qb));
        arrayList.add(new eke(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Yd));
        arrayList.add(new eke(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.dc));
        arrayList.add(new eke(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Zd));
        arrayList.add(new eke(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Yb));
        return arrayList;
    }

    public final boolean h0(String str, boolean z) {
        oeb oebVar = this.I;
        if (oebVar != null) {
            nm.r(oebVar);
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
                            qk.r0(this, ki6.M0(2131743639, null), ki6.M0(2131745058, null), null);
                            return false;
                        }
                        n0(aje.j7, ki6.M0(2131745058, null));
                        return false;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        if (z) {
                            qk.r0(this, ki6.M0(2131743639, null), ki6.M0(2131745061, null), null);
                            return false;
                        }
                        n0(aje.j7, ki6.M0(2131745061, null));
                        return false;
                    }
                }
            } else {
                n0(aje.j7, ki6.M0(2131745061, null));
                return false;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 64) {
                if (z) {
                    qk.r0(this, ki6.M0(2131743639, null), ki6.M0(2131745060, null), null);
                    return false;
                }
                n0(aje.j7, ki6.M0(2131745060, null));
                return false;
            }
            if (!z) {
                TLRPC.TL_theme tL_theme = this.O;
                if (str.equals((tL_theme == null || (r11 = tL_theme.slug) == null) ? "" : "")) {
                    n0(aje.q6, ki6.a0("SetUrlAvailable", null, 2131745064, str));
                    return true;
                }
                n0(aje.z6, ki6.M0(2131745063, null));
                this.H = str;
                oeb oebVar2 = new oeb(this, str, (byte) 27);
                this.I = oebVar2;
                nm.i3(oebVar2, 300L);
            }
            return true;
        } else if (z) {
            qk.r0(this, ki6.M0(2131743639, null), ki6.M0(2131745059, null), null);
            return false;
        } else {
            n0(aje.j7, ki6.M0(2131745059, null));
            return false;
        }
    }

    public final void i0(String str) {
        ?? tLMethod = new TLMethod();
        tLMethod.slug = str;
        tLMethod.title = "";
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ata(this, str, (byte) 17), 2);
    }

    public final void j0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            tg4.g(e, true);
        }
        aje.I1(this.M, this.N, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    public final void k0(TLRPC.TL_error tL_error, mnd mndVar) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            tg4.g(e, true);
        }
        qk.c0(this.currentAccount, tL_error, this, mndVar, new Object[0]);
    }

    public final void l0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void m0() {
        if (!h0(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            qk.r0(this, ki6.M0(2131743639, null), ki6.M0(2131743626, null), null);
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
            zie zieVar = this.M;
            zieVar.a = obj;
            zieVar.J.slug = this.a.getText().toString();
            aje.w1(zieVar, true, true, true);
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
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ata(this, tLMethod, (byte) 18), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new xu0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void n0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        jge jgeVar = this.e;
        boolean z = this.L;
        if (isEmpty) {
            jgeVar.setVisibility(8);
            jge jgeVar2 = this.d;
            if (z) {
                cke.Z(jgeVar2, getParentActivity(), 2131231238, aje.V6);
                return;
            } else {
                cke.Z(jgeVar2, getParentActivity(), 2131231239, aje.V6);
                return;
            }
        }
        jgeVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        jge jgeVar3 = this.d;
        if (z) {
            cke.Z(jgeVar3, getParentActivity(), 2131231240, aje.V6);
        } else {
            jgeVar3.setBackgroundDrawable(null);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yv7.N2);
        getNotificationCenter().b(this, yv7.O2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yv7.N2);
        getNotificationCenter().n(this, yv7.O2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!gj7.g1().getBoolean("view_animations", true) && this.L) {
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
                cke.l(editTextBoldCursor, 30, aje.A6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                cke.l(editTextBoldCursor2, 30, aje.A6, null);
            }
        } catch (Exception e) {
            tg4.g(e, true);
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
