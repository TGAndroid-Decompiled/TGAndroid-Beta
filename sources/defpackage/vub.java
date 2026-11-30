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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class vub extends e implements hq7 {
    public String E;
    public pcb F;
    public boolean G;
    public SpannableStringBuilder H;
    public final boolean I;
    public final wrb J;
    public final vrb K;
    public final TLRPC.TL_theme L;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public r7 c;
    public fpb d;
    public fpb e;
    public qub f;
    public oqb h;
    public fpb n;
    public id r;
    public oh5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public vub(wrb wrbVar, vrb vrbVar, boolean z) {
        super(null);
        TLRPC.TL_theme tL_theme;
        int i;
        this.J = wrbVar;
        this.K = vrbVar;
        if (vrbVar != null) {
            tL_theme = vrbVar.r;
        } else {
            tL_theme = wrbVar.G;
        }
        this.L = tL_theme;
        if (vrbVar != null) {
            i = vrbVar.t;
        } else {
            i = wrbVar.F;
        }
        this.currentAccount = i;
        this.I = z;
    }

    public final boolean Y(String str, boolean z) {
        pcb pcbVar = this.F;
        if (pcbVar != null) {
            hl.r(pcbVar);
            this.F = null;
            this.E = null;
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
                            jj.r0(this, xd6.M0(2131743835, null), xd6.M0(2131745222, null), null);
                            return false;
                        }
                        e0(xrb.p7, xd6.M0(2131745222, null));
                        return false;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        if (z) {
                            jj.r0(this, xd6.M0(2131743835, null), xd6.M0(2131745225, null), null);
                            return false;
                        }
                        e0(xrb.p7, xd6.M0(2131745225, null));
                        return false;
                    }
                }
            } else {
                e0(xrb.p7, xd6.M0(2131745225, null));
                return false;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 64) {
                if (z) {
                    jj.r0(this, xd6.M0(2131743835, null), xd6.M0(2131745224, null), null);
                    return false;
                }
                e0(xrb.p7, xd6.M0(2131745224, null));
                return false;
            }
            if (!z) {
                TLRPC.TL_theme tL_theme = this.L;
                if (str.equals((tL_theme == null || (r11 = tL_theme.slug) == null) ? "" : "")) {
                    e0(xrb.w6, xd6.a0("SetUrlAvailable", null, 2131745228, str));
                    return true;
                }
                e0(xrb.F6, xd6.M0(2131745227, null));
                this.E = str;
                pcb pcbVar2 = new pcb(this, str, (byte) 14);
                this.F = pcbVar2;
                hl.e3(pcbVar2, 300L);
            }
            return true;
        } else if (z) {
            jj.r0(this, xd6.M0(2131743835, null), xd6.M0(2131745223, null), null);
            return false;
        } else {
            e0(xrb.p7, xd6.M0(2131745223, null));
            return false;
        }
    }

    public final void Z(String str) {
        TL_account.createTheme createtheme = new TL_account.createTheme();
        createtheme.slug = str;
        createtheme.title = "";
        createtheme.document = new TLRPC.TL_inputDocumentEmpty();
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(createtheme, new bwa(this, str, (byte) 14), 2);
    }

    public final void a0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            ed4.g(e, true);
        }
        xrb.G1(this.J, this.K, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.jd));
        hashSet.add(Integer.valueOf(xrb.Db));
        hashSet.add(Integer.valueOf(xrb.Cb));
        hashSet.add(Integer.valueOf(xrb.Bb));
        hashSet.add(Integer.valueOf(xrb.Ab));
        hashSet.add(Integer.valueOf(xrb.tb));
        hashSet.add(Integer.valueOf(xrb.sb));
        hashSet.add(Integer.valueOf(xrb.wb));
        hashSet.add(Integer.valueOf(xrb.vb));
        hashSet.add(Integer.valueOf(xrb.ub));
        hashSet.add(Integer.valueOf(xrb.rb));
        hashSet.add(Integer.valueOf(xrb.ta));
        hashSet.add(Integer.valueOf(xrb.Uc));
        hashSet.add(Integer.valueOf(xrb.ra));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.w6));
        hashSet.add(Integer.valueOf(xrb.F6));
        hashSet.add(Integer.valueOf(xrb.p7));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    public final void b0(TLRPC.TL_error tL_error, TL_account.updateTheme updatetheme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            ed4.g(e, true);
        }
        jj.c0(this.currentAccount, tL_error, this, updatetheme, new Object[0]);
    }

    public final void c0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.I;
        if (z) {
            aVar.setTitle(xd6.M0(2131747998, null));
        } else {
            aVar.setTitle(xd6.M0(2131751175, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new fr8(this, (byte) 20));
        this.c = this.actionBar.t().e(1, xd6.M0(2131751311, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        vsb.h(xrb.a7, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new e02((byte) 29));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i2 = xrb.d6;
        vsb.h(i2, null, linearLayout4);
        linearLayout2.addView(this.x, rwe.o(-1, -2));
        oh5 oh5Var = new oh5(context, 23);
        this.s = oh5Var;
        oh5Var.setText(xd6.M0(2131748943, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i3 = xrb.H6;
        vsb.D(editTextBoldCursor2, i3, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i4 = xrb.G6;
        vsb.X(editTextBoldCursor3, i4, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        EditTextBoldCursor editTextBoldCursor4 = this.b;
        if (xd6.a0) {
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
        this.b.setHint(xd6.M0(2131743821, null));
        vsb.v(this.b, i4, null);
        this.b.setCursorSize(hl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, rwe.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final vub b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                r7 r7Var;
                byte b = r2;
                vub vubVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        hl.u1(vubVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (r7Var = vubVar.c) == null) {
                            return false;
                        }
                        r7Var.performClick();
                        return true;
                }
            }
        });
        this.x.addView(new n7c(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, rwe.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor5;
        editTextBoldCursor5.setText(getMessagesController().N2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        vsb.D(this.w, i3, null);
        vsb.X(this.w, i4, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, rwe.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor6;
        editTextBoldCursor6.setTextSize(1, 18.0f);
        vsb.D(this.a, i3, null);
        vsb.X(this.a, i4, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(xd6.M0(2131745221, null));
        vsb.v(this.a, i4, null);
        this.a.setCursorSize(hl.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, rwe.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final vub b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                r7 r7Var;
                byte b = r2;
                vub vubVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        hl.u1(vubVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (r7Var = vubVar.c) == null) {
                            return false;
                        }
                        r7Var.performClick();
                        return true;
                }
            }
        });
        this.a.addTextChangedListener(new xj6(this, (byte) 18));
        if (z) {
            this.a.setOnFocusChangeListener(new ts0(this, (byte) 19));
        }
        fpb fpbVar = new fpb(context);
        this.e = fpbVar;
        int i5 = xrb.b7;
        vsb.Z(fpbVar, context, 2131231236, i5);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, rwe.o(-1, -2));
        fpb fpbVar2 = new fpb(context);
        this.d = fpbVar2;
        fpbVar2.getTextView().setMovementMethod(new dl((byte) 3));
        vsb.C(this.d.getTextView(), xrb.K6, null);
        fpb fpbVar3 = this.d;
        if (z) {
            fpbVar3.setText(hl.T2(xd6.M0(2131743830, null)));
        } else {
            SpannableStringBuilder T2 = hl.T2(xd6.M0(2131743789, null));
            this.H = T2;
            fpbVar3.setText(T2);
        }
        linearLayout2.addView(this.d, rwe.o(-1, -2));
        fpb fpbVar4 = this.d;
        if (z) {
            vsb.Z(fpbVar4, context, 2131231235, i5);
            qub qubVar = new qub(context, this.parentLayout, 1);
            this.f = qubVar;
            linearLayout2.addView(qubVar, rwe.o(-1, -2));
            oqb oqbVar = new oqb(context);
            this.h = oqbVar;
            hf0 L0 = xrb.L0(true);
            rsb M = vsb.M(i2);
            rsb M2 = vsb.M(xrb.i6);
            oqbVar.setBackground(L0);
            vsb.j(oqbVar, L0, M, M2, null);
            this.h.b(xd6.M0(2131743446, null), false);
            linearLayout2.addView(this.h, rwe.o(-1, -2));
            this.h.setOnClickListener(new anb(this, context, (byte) 2));
            fpb fpbVar5 = new fpb(context);
            this.n = fpbVar5;
            fpbVar5.setText(hl.T2(xd6.M0(2131743445, null)));
            vsb.Z(this.n, context, 2131231236, i5);
            linearLayout2.addView(this.n, rwe.o(-1, -2));
        } else {
            vsb.Z(fpbVar4, context, 2131231236, i5);
        }
        TLRPC.TL_theme tL_theme = this.L;
        if (tL_theme != null) {
            this.G = true;
            this.b.setText(tL_theme.title);
            EditTextBoldCursor editTextBoldCursor7 = this.b;
            editTextBoldCursor7.setSelection(editTextBoldCursor7.length());
            this.a.setText(tL_theme.slug);
            EditTextBoldCursor editTextBoldCursor8 = this.a;
            editTextBoldCursor8.setSelection(editTextBoldCursor8.length());
            this.G = false;
        }
        return this.fragmentView;
    }

    public final void d0() {
        if (!Y(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            jj.r0(this, xd6.M0(2131743835, null), xd6.M0(2131743822, null), null);
            return;
        }
        boolean z = this.I;
        TLRPC.TL_theme tL_theme = this.L;
        if (z) {
            String str = tL_theme.title;
            id idVar = new id(3, null, getParentActivity());
            this.r = idVar;
            idVar.setOnCancelListener(new Object());
            this.r.show();
            String obj = this.b.getText().toString();
            tL_theme.title = obj;
            wrb wrbVar = this.J;
            wrbVar.a = obj;
            wrbVar.G.slug = this.a.getText().toString();
            xrb.v1(wrbVar, true, true, true);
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
        this.r = new id(3, null, getParentActivity());
        TL_account.updateTheme updatetheme = new TL_account.updateTheme();
        TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
        tL_inputTheme.id = tL_theme.id;
        tL_inputTheme.access_hash = tL_theme.access_hash;
        updatetheme.theme = tL_inputTheme;
        updatetheme.format = "android";
        updatetheme.slug = obj2;
        int i = updatetheme.flags;
        updatetheme.title = obj3;
        updatetheme.flags = i | 3;
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatetheme, new bwa(this, updatetheme, (byte) 15), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new gt0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        id idVar;
        id idVar2;
        int i3 = lq7.L2;
        vrb vrbVar = this.K;
        wrb wrbVar = this.J;
        if (i == i3) {
            wrb wrbVar2 = (wrb) objArr[0];
            vrb vrbVar2 = (vrb) objArr[1];
            if (wrbVar2 == wrbVar && vrbVar2 == vrbVar && (idVar2 = this.r) != null) {
                try {
                    idVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                xrb.t(wrbVar, true, false);
                finishFragment();
            }
        } else if (i == lq7.M2) {
            wrb wrbVar3 = (wrb) objArr[0];
            vrb vrbVar3 = (vrb) objArr[1];
            if (wrbVar3 == wrbVar && vrbVar3 == vrbVar && (idVar = this.r) != null) {
                try {
                    idVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                }
            }
        }
    }

    public final void e0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        fpb fpbVar = this.e;
        boolean z = this.I;
        if (isEmpty) {
            fpbVar.setVisibility(8);
            fpb fpbVar2 = this.d;
            if (z) {
                vsb.Z(fpbVar2, getParentActivity(), 2131231235, xrb.b7);
                return;
            } else {
                vsb.Z(fpbVar2, getParentActivity(), 2131231236, xrb.b7);
                return;
            }
        }
        fpbVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        fpb fpbVar3 = this.d;
        if (z) {
            vsb.Z(fpbVar3, getParentActivity(), 2131231237, xrb.b7);
        } else {
            fpbVar3.setBackgroundDrawable(null);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.k6));
        arrayList.add(new xsb(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.l6));
        arrayList.add(new xsb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Vc));
        arrayList.add(new xsb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Wc));
        arrayList.add(new xsb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Ld));
        arrayList.add(new xsb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Rb));
        arrayList.add(new xsb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Nd));
        arrayList.add(new xsb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Tb));
        arrayList.add(new xsb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Pd));
        arrayList.add(new xsb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Ub));
        arrayList.add(new xsb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Rd));
        arrayList.add(new xsb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Wb));
        arrayList.add(new xsb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.ee));
        arrayList.add(new xsb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.jc));
        arrayList.add(new xsb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.fe));
        arrayList.add(new xsb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.ec));
        return arrayList;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, lq7.L2);
        getNotificationCenter().b(this, lq7.M2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, lq7.L2);
        getNotificationCenter().n(this, lq7.M2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!ef7.e1().getBoolean("view_animations", true) && this.I) {
            this.a.requestFocus();
            hl.F3(this.a);
        }
        hl.W2(getParentActivity(), this.classGuid);
        hl.z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                vsb.l(editTextBoldCursor, 30, xrb.G6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                vsb.l(editTextBoldCursor2, 30, xrb.G6, null);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !this.I) {
            this.a.requestFocus();
            hl.F3(this.a);
        }
    }
}
