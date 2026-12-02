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
public final class vwb extends e implements as7 {
    public String E;
    public ieb F;
    public boolean G;
    public SpannableStringBuilder H;
    public final boolean I;
    public final wtb J;
    public final vtb K;
    public final TLRPC.TL_theme L;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public r7 c;
    public grb d;
    public grb e;
    public qwb f;
    public osb h;
    public grb n;
    public pd r;
    public gj5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public vwb(wtb wtbVar, vtb vtbVar, boolean z) {
        super(null);
        TLRPC.TL_theme tL_theme;
        int i;
        this.J = wtbVar;
        this.K = vtbVar;
        if (vtbVar != null) {
            tL_theme = vtbVar.r;
        } else {
            tL_theme = wtbVar.G;
        }
        this.L = tL_theme;
        if (vtbVar != null) {
            i = vtbVar.t;
        } else {
            i = wtbVar.F;
        }
        this.currentAccount = i;
        this.I = z;
    }

    public final boolean Z(String str, boolean z) {
        ieb iebVar = this.F;
        if (iebVar != null) {
            ol.r(iebVar);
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
                            qj.r0(this, pf6.M0(2131743829, null), pf6.M0(2131745217, null), null);
                            return false;
                        }
                        f0(xtb.p7, pf6.M0(2131745217, null));
                        return false;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        if (z) {
                            qj.r0(this, pf6.M0(2131743829, null), pf6.M0(2131745220, null), null);
                            return false;
                        }
                        f0(xtb.p7, pf6.M0(2131745220, null));
                        return false;
                    }
                }
            } else {
                f0(xtb.p7, pf6.M0(2131745220, null));
                return false;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 64) {
                if (z) {
                    qj.r0(this, pf6.M0(2131743829, null), pf6.M0(2131745219, null), null);
                    return false;
                }
                f0(xtb.p7, pf6.M0(2131745219, null));
                return false;
            }
            if (!z) {
                TLRPC.TL_theme tL_theme = this.L;
                if (str.equals((tL_theme == null || (r11 = tL_theme.slug) == null) ? "" : "")) {
                    f0(xtb.w6, pf6.a0("SetUrlAvailable", null, 2131745223, str));
                    return true;
                }
                f0(xtb.F6, pf6.M0(2131745222, null));
                this.E = str;
                ieb iebVar2 = new ieb(this, str, (byte) 15);
                this.F = iebVar2;
                ol.e3(iebVar2, 300L);
            }
            return true;
        } else if (z) {
            qj.r0(this, pf6.M0(2131743829, null), pf6.M0(2131745218, null), null);
            return false;
        } else {
            f0(xtb.p7, pf6.M0(2131745218, null));
            return false;
        }
    }

    public final void a0(String str) {
        TL_account.createTheme createtheme = new TL_account.createTheme();
        createtheme.slug = str;
        createtheme.title = "";
        createtheme.document = new TLRPC.TL_inputDocumentEmpty();
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(createtheme, new zxa(this, str, (byte) 14), 2);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.jd));
        hashSet.add(Integer.valueOf(xtb.Db));
        hashSet.add(Integer.valueOf(xtb.Cb));
        hashSet.add(Integer.valueOf(xtb.Bb));
        hashSet.add(Integer.valueOf(xtb.Ab));
        hashSet.add(Integer.valueOf(xtb.tb));
        hashSet.add(Integer.valueOf(xtb.sb));
        hashSet.add(Integer.valueOf(xtb.wb));
        hashSet.add(Integer.valueOf(xtb.vb));
        hashSet.add(Integer.valueOf(xtb.ub));
        hashSet.add(Integer.valueOf(xtb.rb));
        hashSet.add(Integer.valueOf(xtb.ta));
        hashSet.add(Integer.valueOf(xtb.Uc));
        hashSet.add(Integer.valueOf(xtb.ra));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.w6));
        hashSet.add(Integer.valueOf(xtb.F6));
        hashSet.add(Integer.valueOf(xtb.p7));
        hashSet.add(Integer.valueOf(xtb.B6));
        hashSet.add(Integer.valueOf(xtb.L6));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.s8));
    }

    public final void b0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            ve4.g(e, true);
        }
        xtb.G1(this.J, this.K, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    public final void c0(TLRPC.TL_error tL_error, TL_account.updateTheme updatetheme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            ve4.g(e, true);
        }
        qj.c0(this.currentAccount, tL_error, this, updatetheme, new Object[0]);
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.I;
        if (z) {
            aVar.setTitle(pf6.M0(2131747995, null));
        } else {
            aVar.setTitle(pf6.M0(2131751175, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 19));
        this.c = this.actionBar.w().e(1, pf6.M0(2131751311, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        vub.h(xtb.a7, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new d12((byte) 29));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i2 = xtb.d6;
        vub.h(i2, null, linearLayout4);
        linearLayout2.addView(this.x, tye.o(-1, -2));
        gj5 gj5Var = new gj5(context, 23);
        this.s = gj5Var;
        gj5Var.setText(pf6.M0(2131748943, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i3 = xtb.H6;
        vub.D(editTextBoldCursor2, i3, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i4 = xtb.G6;
        vub.X(editTextBoldCursor3, i4, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        EditTextBoldCursor editTextBoldCursor4 = this.b;
        if (pf6.a0) {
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
        this.b.setHint(pf6.M0(2131743815, null));
        vub.v(this.b, i4, null);
        this.b.setCursorSize(ol.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, tye.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final vwb b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                r7 r7Var;
                byte b = r2;
                vwb vwbVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        ol.u1(vwbVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (r7Var = vwbVar.c) == null) {
                            return false;
                        }
                        r7Var.performClick();
                        return true;
                }
            }
        });
        this.x.addView(new n9c(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, tye.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor5;
        editTextBoldCursor5.setText(getMessagesController().N2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        vub.D(this.w, i3, null);
        vub.X(this.w, i4, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, tye.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor6;
        editTextBoldCursor6.setTextSize(1, 18.0f);
        vub.D(this.a, i3, null);
        vub.X(this.a, i4, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(pf6.M0(2131745216, null));
        vub.v(this.a, i4, null);
        this.a.setCursorSize(ol.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, tye.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final vwb b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                r7 r7Var;
                byte b = r2;
                vwb vwbVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        ol.u1(vwbVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (r7Var = vwbVar.c) == null) {
                            return false;
                        }
                        r7Var.performClick();
                        return true;
                }
            }
        });
        this.a.addTextChangedListener(new pl6(this, (byte) 18));
        if (z) {
            this.a.setOnFocusChangeListener(new rt0(this, (byte) 19));
        }
        grb grbVar = new grb(context);
        this.e = grbVar;
        int i5 = xtb.b7;
        vub.Z(grbVar, context, 2131231236, i5);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, tye.o(-1, -2));
        grb grbVar2 = new grb(context);
        this.d = grbVar2;
        grbVar2.getTextView().setMovementMethod(new kl((byte) 3));
        vub.C(this.d.getTextView(), xtb.K6, null);
        grb grbVar3 = this.d;
        if (z) {
            grbVar3.setText(ol.T2(pf6.M0(2131743824, null)));
        } else {
            SpannableStringBuilder T2 = ol.T2(pf6.M0(2131743783, null));
            this.H = T2;
            grbVar3.setText(T2);
        }
        linearLayout2.addView(this.d, tye.o(-1, -2));
        grb grbVar4 = this.d;
        if (z) {
            vub.Z(grbVar4, context, 2131231235, i5);
            qwb qwbVar = new qwb(context, this.parentLayout, 1);
            this.f = qwbVar;
            linearLayout2.addView(qwbVar, tye.o(-1, -2));
            osb osbVar = new osb(context);
            this.h = osbVar;
            eg0 L0 = xtb.L0(true);
            rub M = vub.M(i2);
            rub M2 = vub.M(xtb.i6);
            osbVar.setBackground(L0);
            vub.j(osbVar, L0, M, M2, null);
            this.h.b(pf6.M0(2131743440, null), false);
            linearLayout2.addView(this.h, tye.o(-1, -2));
            this.h.setOnClickListener(new aob(this, context, (byte) 3));
            grb grbVar5 = new grb(context);
            this.n = grbVar5;
            grbVar5.setText(ol.T2(pf6.M0(2131743439, null)));
            vub.Z(this.n, context, 2131231236, i5);
            linearLayout2.addView(this.n, tye.o(-1, -2));
        } else {
            vub.Z(grbVar4, context, 2131231236, i5);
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

    public final void d0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pd pdVar;
        pd pdVar2;
        int i3 = es7.L2;
        vtb vtbVar = this.K;
        wtb wtbVar = this.J;
        if (i == i3) {
            wtb wtbVar2 = (wtb) objArr[0];
            vtb vtbVar2 = (vtb) objArr[1];
            if (wtbVar2 == wtbVar && vtbVar2 == vtbVar && (pdVar2 = this.r) != null) {
                try {
                    pdVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                xtb.t(wtbVar, true, false);
                finishFragment();
            }
        } else if (i == es7.M2) {
            wtb wtbVar3 = (wtb) objArr[0];
            vtb vtbVar3 = (vtb) objArr[1];
            if (wtbVar3 == wtbVar && vtbVar3 == vtbVar && (pdVar = this.r) != null) {
                try {
                    pdVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
            }
        }
    }

    public final void e0() {
        if (!Z(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            qj.r0(this, pf6.M0(2131743829, null), pf6.M0(2131743816, null), null);
            return;
        }
        boolean z = this.I;
        TLRPC.TL_theme tL_theme = this.L;
        if (z) {
            String str = tL_theme.title;
            pd pdVar = new pd(3, null, getParentActivity());
            this.r = pdVar;
            pdVar.setOnCancelListener(new Object());
            this.r.show();
            String obj = this.b.getText().toString();
            tL_theme.title = obj;
            wtb wtbVar = this.J;
            wtbVar.a = obj;
            wtbVar.G.slug = this.a.getText().toString();
            xtb.v1(wtbVar, true, true, true);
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
        this.r = new pd(3, null, getParentActivity());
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
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatetheme, new zxa(this, updatetheme, (byte) 15), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new eu0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void f0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        grb grbVar = this.e;
        boolean z = this.I;
        if (isEmpty) {
            grbVar.setVisibility(8);
            grb grbVar2 = this.d;
            if (z) {
                vub.Z(grbVar2, getParentActivity(), 2131231235, xtb.b7);
                return;
            } else {
                vub.Z(grbVar2, getParentActivity(), 2131231236, xtb.b7);
                return;
            }
        }
        grbVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        grb grbVar3 = this.d;
        if (z) {
            vub.Z(grbVar3, getParentActivity(), 2131231237, xtb.b7);
        } else {
            grbVar3.setBackgroundDrawable(null);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xub(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.k6));
        arrayList.add(new xub(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.l6));
        arrayList.add(new xub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.Vc));
        arrayList.add(new xub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.Wc));
        arrayList.add(new xub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.Ld));
        arrayList.add(new xub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.Rb));
        arrayList.add(new xub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.Nd));
        arrayList.add(new xub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.Tb));
        arrayList.add(new xub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.Pd));
        arrayList.add(new xub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.Ub));
        arrayList.add(new xub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.Rd));
        arrayList.add(new xub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.Wb));
        arrayList.add(new xub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.ee));
        arrayList.add(new xub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.jc));
        arrayList.add(new xub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.fe));
        arrayList.add(new xub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.ec));
        return arrayList;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, es7.L2);
        getNotificationCenter().b(this, es7.M2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, es7.L2);
        getNotificationCenter().n(this, es7.M2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!zg7.e1().getBoolean("view_animations", true) && this.I) {
            this.a.requestFocus();
            ol.F3(this.a);
        }
        ol.W2(getParentActivity(), this.classGuid);
        ol.z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                vub.l(editTextBoldCursor, 30, xtb.G6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                vub.l(editTextBoldCursor2, 30, xtb.G6, null);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !this.I) {
            this.a.requestFocus();
            ol.F3(this.a);
        }
    }
}
