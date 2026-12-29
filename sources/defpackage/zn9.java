package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import android.widget.FrameLayout;
import j$.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
public final class zn9 extends e implements ax7 {
    public static boolean s;
    public static HashSet w;
    public o66 a;
    public ch9 b;
    public o66 c;
    public h64 d;
    public int e;
    public ArrayList f;
    public ArrayList h;
    public HashSet n;
    public HashSet r;

    public zn9() {
        super(null);
        this.e = -1;
    }

    public static void h0(boolean z) {
        boolean z2 = mk7.g1().getBoolean("translate_button_restricted_languages_changed", false);
        if (mk7.g1().getInt("translate_button_restricted_languages_version", 0) == 2 && (!z || z2)) {
            return;
        }
        ao0 ao0Var = new ao0((byte) 24);
        final HashSet hashSet = new HashSet();
        Utilities.v(0, new ubf() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                HashSet hashSet2 = hashSet;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        try {
                            String str = fj6.D0().B.f;
                            if (h2f.H0(str, null, null) != null) {
                                hashSet2.add(str);
                            }
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                        runnable.run();
                        return;
                    case 1:
                        try {
                            String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                            if (h2f.H0(language, null, null) != null) {
                                hashSet2.add(language);
                            }
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                        }
                        runnable.run();
                        return;
                    default:
                        try {
                            InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                            for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                                for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                                    if ("keyboard".equals(inputMethodSubtype.getMode())) {
                                        String locale = inputMethodSubtype.getLocale();
                                        if (locale != null && locale.contains("_")) {
                                            locale = locale.split("_")[0];
                                        }
                                        if (h2f.H0(locale, null, null) != null) {
                                            hashSet2.add(locale);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            ug4.g(e3, true);
                        }
                        runnable.run();
                        return;
                }
            }
        }, new ubf() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                HashSet hashSet2 = hashSet;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        try {
                            String str = fj6.D0().B.f;
                            if (h2f.H0(str, null, null) != null) {
                                hashSet2.add(str);
                            }
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                        runnable.run();
                        return;
                    case 1:
                        try {
                            String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                            if (h2f.H0(language, null, null) != null) {
                                hashSet2.add(language);
                            }
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                        }
                        runnable.run();
                        return;
                    default:
                        try {
                            InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                            for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                                for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                                    if ("keyboard".equals(inputMethodSubtype.getMode())) {
                                        String locale = inputMethodSubtype.getLocale();
                                        if (locale != null && locale.contains("_")) {
                                            locale = locale.split("_")[0];
                                        }
                                        if (h2f.H0(locale, null, null) != null) {
                                            hashSet2.add(locale);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            ug4.g(e3, true);
                        }
                        runnable.run();
                        return;
                }
            }
        }, new ubf() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                HashSet hashSet2 = hashSet;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        try {
                            String str = fj6.D0().B.f;
                            if (h2f.H0(str, null, null) != null) {
                                hashSet2.add(str);
                            }
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                        runnable.run();
                        return;
                    case 1:
                        try {
                            String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                            if (h2f.H0(language, null, null) != null) {
                                hashSet2.add(language);
                            }
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                        }
                        runnable.run();
                        return;
                    default:
                        try {
                            InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                            for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                                for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                                    if ("keyboard".equals(inputMethodSubtype.getMode())) {
                                        String locale = inputMethodSubtype.getLocale();
                                        if (locale != null && locale.contains("_")) {
                                            locale = locale.split("_")[0];
                                        }
                                        if (h2f.H0(locale, null, null) != null) {
                                            hashSet2.add(locale);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            ug4.g(e3, true);
                        }
                        runnable.run();
                        return;
                }
            }
        }, new yn9(ao0Var, hashSet, (byte) 0));
    }

    public static void i0() {
        s = false;
        mk7.g1().edit().remove("translate_button_restricted_languages_changed").remove("translate_button_restricted_languages_version").remove("translate_button_restricted_languages").apply();
        h0(false);
    }

    public static HashSet k0() {
        if (!s) {
            HashSet hashSet = null;
            Set<String> stringSet = mk7.g1().getStringSet("translate_button_restricted_languages", null);
            if (stringSet != null) {
                hashSet = new HashSet(stringSet);
            }
            w = hashSet;
            s = true;
        }
        HashSet hashSet2 = w;
        if (hashSet2 == null) {
            HashSet hashSet3 = new HashSet(zuh.a(1));
            Collections.addAll(hashSet3, fj6.D0().B.f);
            w = hashSet3;
            return hashSet3;
        }
        return hashSet2;
    }

    public static void n0(HashSet hashSet, Boolean bool) {
        w = hashSet;
        s = true;
        SharedPreferences.Editor edit = mk7.g1().edit();
        if (hashSet == null) {
            edit.remove("translate_button_restricted_languages");
        } else {
            edit.putStringSet("translate_button_restricted_languages", hashSet);
        }
        if (bool == null) {
            edit.remove("translate_button_restricted_languages_changed");
        } else if (bool.booleanValue()) {
            edit.putBoolean("translate_button_restricted_languages_changed", true);
        }
        edit.apply();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(fj6.M0(2131751281, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 12));
        nva a = this.simpleActionBar.E().a(0, 2131232517);
        a.O();
        a.H0 = new s30(this, (byte) 21);
        a.setSearchFieldHint(fj6.M0(2131745365, null));
        this.a = new o66(this, context, false, (byte) 1);
        this.c = new o66(this, context, true, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        h64 h64Var = new h64(context, null);
        this.d = h64Var;
        h64Var.setText(fj6.M0(2131747703, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.z1();
        this.b.setEmptyView(this.d);
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new xb6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        frameLayout.addView(this.b, euh.c(-1.0f, -1));
        frameLayout.addView(this.d, euh.c(-1.0f, -1));
        this.b.setOnItemClickListener(new c99(this, (byte) 4));
        this.b.setOnScrollListener(new xd7(this, (byte) 18));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.H4 && this.a != null) {
            j0();
            this.a.f();
        }
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.W6));
        arrayList.add(new cne(this.b, 0, new Class[]{a66.class}, new String[]{"checkImage"}, (Drawable[]) null, (bne) null, yle.vi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.h = x3f.p();
        String str = fj6.D0().B.f;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(this.n);
        p3f p3fVar = null;
        int i = 0;
        while (i < this.h.size()) {
            p3f p3fVar2 = (p3f) this.h.get(i);
            if (TextUtils.equals(p3fVar2.a, str)) {
                arrayList2.remove(p3fVar2.a);
                this.h.remove(i);
                i--;
                p3fVar = p3fVar2;
            } else if (this.n.contains(p3fVar2.a)) {
                arrayList.add(p3fVar2);
                arrayList2.remove(p3fVar2.a);
                this.h.remove(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ?? obj = new Object();
            String str2 = (String) arrayList2.get(i2);
            obj.a = str2;
            String upperCase = str2.toUpperCase();
            obj.b = upperCase;
            obj.c = upperCase;
            obj.d = obj.a.toLowerCase();
            arrayList.add(obj);
        }
        this.e = 0;
        this.h.addAll(0, arrayList);
        int size = arrayList.size() + this.e;
        this.e = size;
        if (p3fVar != null) {
            this.h.add(0, p3fVar);
            size = this.e + 1;
            this.e = size;
        }
        if (size <= 0) {
            this.e = -1;
        }
    }

    public final void l0(int i, View view) {
        boolean z;
        p3f p3fVar;
        ArrayList arrayList;
        if (getParentActivity() != null && this.parentLayout != null && (view instanceof uie)) {
            int i2 = 0;
            if (this.b.getAdapter() == this.c) {
                z = true;
            } else {
                z = false;
            }
            if (z && (arrayList = this.f) != null) {
                p3fVar = (p3f) arrayList.get(i);
            } else {
                int i3 = this.e;
                if (i3 >= 0 && i > i3) {
                    i--;
                }
                if (i >= 0 && i < this.h.size()) {
                    p3fVar = (p3f) this.h.get(i);
                } else {
                    p3fVar = null;
                }
            }
            if (p3fVar != null && p3fVar.a != null) {
                cj6 cj6Var = fj6.D0().B;
                String str = p3fVar.a;
                boolean contains = this.r.contains(str);
                HashSet hashSet = this.r;
                if (contains) {
                    Collection.EL.removeIf(hashSet, new l66(str, (byte) 2));
                } else {
                    hashSet.add(str);
                }
                if (this.r.size() == 1 && this.r.contains(cj6Var.f)) {
                    n0(null, null);
                } else {
                    n0(this.r, Boolean.TRUE);
                }
                if (z) {
                    int i4 = 0;
                    while (i2 < this.f.size()) {
                        if (TextUtils.equals(str, ((p3f) this.f.get(i2)).a)) {
                            m0(i4);
                        }
                        i2++;
                        i4++;
                    }
                } else {
                    int i5 = 0;
                    while (i2 < this.h.size()) {
                        if (i5 == this.e) {
                            i5++;
                        }
                        if (TextUtils.equals(str, ((p3f) this.h.get(i2)).a)) {
                            m0(i5);
                        }
                        i2++;
                        i5++;
                    }
                }
                mk7.w1(this.currentAccount).o4.i();
            }
        }
    }

    public final void m0(int i) {
        int b;
        gh9 adapter = this.b.getAdapter();
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            ci9 W = this.b.W(this.b.getChildAt(i2));
            if (W != null && (b = W.b()) != -1 && b == i) {
                adapter.t(W, i);
                return;
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        this.n = k0();
        this.r = k0();
        j0();
        fj6.D0().V0(this.currentAccount, true);
        ex7.e().b(this, ex7.H4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.e().n(this, ex7.H4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        o66 o66Var = this.a;
        if (o66Var != null) {
            o66Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
