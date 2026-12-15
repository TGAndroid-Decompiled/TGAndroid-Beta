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
public final class ym9 extends e implements nv7 {
    public static boolean s;
    public static HashSet w;
    public a66 a;
    public dg9 b;
    public a66 c;
    public b64 d;
    public int e;
    public ArrayList f;
    public ArrayList h;
    public HashSet n;
    public HashSet r;

    public ym9() {
        super(null);
        this.e = -1;
    }

    public static void a0(boolean z) {
        boolean z2 = lj7.e1().getBoolean("translate_button_restricted_languages_changed", false);
        if (lj7.e1().getInt("translate_button_restricted_languages_version", 0) == 2 && (!z || z2)) {
            return;
        }
        jn0 jn0Var = new jn0((byte) 23);
        final HashSet hashSet = new HashSet();
        Utilities.u(0, new xmc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                HashSet hashSet2 = hashSet;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        try {
                            String str = hi6.D0().B.f;
                            if (xdc.F0(str, null, null, false) != null) {
                                hashSet2.add(str);
                            }
                        } catch (Exception e) {
                            bg4.g(e, true);
                        }
                        runnable.run();
                        return;
                    case 1:
                        try {
                            String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                            if (xdc.F0(language, null, null, false) != null) {
                                hashSet2.add(language);
                            }
                        } catch (Exception e2) {
                            bg4.g(e2, true);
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
                                        if (xdc.F0(locale, null, null, false) != null) {
                                            hashSet2.add(locale);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            bg4.g(e3, true);
                        }
                        runnable.run();
                        return;
                }
            }
        }, new xmc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                HashSet hashSet2 = hashSet;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        try {
                            String str = hi6.D0().B.f;
                            if (xdc.F0(str, null, null, false) != null) {
                                hashSet2.add(str);
                            }
                        } catch (Exception e) {
                            bg4.g(e, true);
                        }
                        runnable.run();
                        return;
                    case 1:
                        try {
                            String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                            if (xdc.F0(language, null, null, false) != null) {
                                hashSet2.add(language);
                            }
                        } catch (Exception e2) {
                            bg4.g(e2, true);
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
                                        if (xdc.F0(locale, null, null, false) != null) {
                                            hashSet2.add(locale);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            bg4.g(e3, true);
                        }
                        runnable.run();
                        return;
                }
            }
        }, new xmc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                HashSet hashSet2 = hashSet;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        try {
                            String str = hi6.D0().B.f;
                            if (xdc.F0(str, null, null, false) != null) {
                                hashSet2.add(str);
                            }
                        } catch (Exception e) {
                            bg4.g(e, true);
                        }
                        runnable.run();
                        return;
                    case 1:
                        try {
                            String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                            if (xdc.F0(language, null, null, false) != null) {
                                hashSet2.add(language);
                            }
                        } catch (Exception e2) {
                            bg4.g(e2, true);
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
                                        if (xdc.F0(locale, null, null, false) != null) {
                                            hashSet2.add(locale);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            bg4.g(e3, true);
                        }
                        runnable.run();
                        return;
                }
            }
        }, new l85(jn0Var, hashSet, (byte) 29));
    }

    public static void b0() {
        s = false;
        lj7.e1().edit().remove("translate_button_restricted_languages_changed").remove("translate_button_restricted_languages_version").remove("translate_button_restricted_languages").apply();
        a0(false);
    }

    public static HashSet d0() {
        if (!s) {
            HashSet hashSet = null;
            Set<String> stringSet = lj7.e1().getStringSet("translate_button_restricted_languages", null);
            if (stringSet != null) {
                hashSet = new HashSet(stringSet);
            }
            w = hashSet;
            s = true;
        }
        HashSet hashSet2 = w;
        if (hashSet2 == null) {
            HashSet hashSet3 = new HashSet(e4f.a(1));
            Collections.addAll(hashSet3, hi6.D0().B.f);
            w = hashSet3;
            return hashSet3;
        }
        return hashSet2;
    }

    public static void g0(HashSet hashSet, Boolean bool) {
        w = hashSet;
        s = true;
        SharedPreferences.Editor edit = lj7.e1().edit();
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
        hashSet.add(Integer.valueOf(cyb.u6));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.c6));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
        hashSet.add(Integer.valueOf(cyb.X5));
    }

    public final void c0() {
        this.h = hfc.n();
        String str = hi6.D0().B.f;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(this.n);
        zec zecVar = null;
        int i = 0;
        while (i < this.h.size()) {
            zec zecVar2 = (zec) this.h.get(i);
            if (TextUtils.equals(zecVar2.a, str)) {
                arrayList2.remove(zecVar2.a);
                this.h.remove(i);
                i--;
                zecVar = zecVar2;
            } else if (this.n.contains(zecVar2.a)) {
                arrayList.add(zecVar2);
                arrayList2.remove(zecVar2.a);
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
        if (zecVar != null) {
            this.h.add(0, zecVar);
            size = this.e + 1;
            this.e = size;
        }
        if (size <= 0) {
            this.e = -1;
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(hi6.M0(2131751317, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ow8(this, (byte) 9));
        iva a = this.simpleActionBar.D().a(0, 2131232512);
        a.N();
        a.E0 = new y20(this, (byte) 21);
        a.setSearchFieldHint(hi6.M0(2131745476, null));
        this.a = new a66(this, context, false, (byte) 1);
        this.c = new a66(this, context, true, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        b64 b64Var = new b64(context, null);
        this.d = b64Var;
        b64Var.setText(hi6.M0(2131747813, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        dg9 dg9Var = new dg9(context, null);
        this.b = dg9Var;
        dg9Var.y1();
        this.b.setEmptyView(this.d);
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new nb6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        frameLayout.addView(this.b, h3f.c(-1.0f, -1));
        frameLayout.addView(this.d, h3f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new gc9(this, (byte) 3));
        this.b.setOnScrollListener(new zo7(this, (byte) 16));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.D4 && this.a != null) {
            c0();
            this.a.f();
        }
    }

    public final void e0(int i, View view) {
        boolean z;
        zec zecVar;
        ArrayList arrayList;
        if (getParentActivity() != null && this.parentLayout != null && (view instanceof bvb)) {
            int i2 = 0;
            if (this.b.getAdapter() == this.c) {
                z = true;
            } else {
                z = false;
            }
            if (z && (arrayList = this.f) != null) {
                zecVar = (zec) arrayList.get(i);
            } else {
                int i3 = this.e;
                if (i3 >= 0 && i > i3) {
                    i--;
                }
                if (i >= 0 && i < this.h.size()) {
                    zecVar = (zec) this.h.get(i);
                } else {
                    zecVar = null;
                }
            }
            if (zecVar != null && zecVar.a != null) {
                ei6 ei6Var = hi6.D0().B;
                String str = zecVar.a;
                boolean contains = this.r.contains(str);
                HashSet hashSet = this.r;
                if (contains) {
                    Collection.EL.removeIf(hashSet, new y56(str, (byte) 2));
                } else {
                    hashSet.add(str);
                }
                if (this.r.size() == 1 && this.r.contains(ei6Var.f)) {
                    g0(null, null);
                } else {
                    g0(this.r, Boolean.TRUE);
                }
                if (z) {
                    int i4 = 0;
                    while (i2 < this.f.size()) {
                        if (TextUtils.equals(str, ((zec) this.f.get(i2)).a)) {
                            f0(i4);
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
                        if (TextUtils.equals(str, ((zec) this.h.get(i2)).a)) {
                            f0(i5);
                        }
                        i2++;
                        i5++;
                    }
                }
                lj7.s1(this.currentAccount).l4.g();
            }
        }
    }

    public final void f0(int i) {
        int b;
        ig9 adapter = this.b.getAdapter();
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            eh9 V = this.b.V(this.b.getChildAt(i2));
            if (V != null && (b = V.b()) != -1 && b == i) {
                adapter.t(V, i);
                return;
            }
        }
    }

    @Override
    public final dg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gzb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.W6));
        arrayList.add(new gzb(this.b, 0, new Class[]{p56.class}, new String[]{"checkImage"}, (Drawable[]) null, (fzb) null, cyb.vi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.n = d0();
        this.r = d0();
        c0();
        hi6.D0().V0(this.currentAccount, true);
        rv7.e().b(this, rv7.D4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rv7.e().n(this, rv7.D4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        a66 a66Var = this.a;
        if (a66Var != null) {
            a66Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
