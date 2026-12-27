package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class z62 extends h42 {
    public byte M;
    public final n62 N;
    public final n62 O;
    public final r62 P;
    public final r62 Q;
    public final fm4 R;
    public final y62 S;
    public final v52 T;
    public final u4b U;
    public final u4b V;
    public final gq4 W;
    public AnimatorSet a0;
    public final it4 b0;
    public boolean c0;
    public final m62 d0;
    public float e0;
    public boolean f0;
    public File g0;
    public boolean h0;
    public p62 i0;
    public final HashMap j0;
    public final ArrayList k0;
    public final HashMap l0;
    public boolean m0;
    public int n0;
    public boolean o0;
    public final boolean p0;
    public boolean q0;
    public int r0;
    public int s0;
    public boolean t0;
    public boolean u0;
    public final tl v0;
    public ValueAnimator w0;
    public boolean x0;

    public z62(int i, t42 t42Var, krd krdVar, Context context) {
        super(t42Var, krdVar, context);
        boolean z;
        boolean z2;
        int i2;
        Cursor cursor;
        String str;
        this.h0 = false;
        this.j0 = new HashMap();
        this.k0 = new ArrayList();
        this.l0 = new HashMap();
        this.n0 = -1;
        this.r0 = -1;
        int i3 = 3;
        this.v0 = new tl(this, (byte) 3);
        r62 r62Var = new r62(this, context);
        this.P = r62Var;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.p0 = z;
        if (i == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.u0 = z2;
        this.t0 = pxa.I0;
        try {
            if (z2) {
                try {
                    Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data", "duration", "_size", "mime_type"}, "is_music != 0", null, "date_added DESC");
                    while (query.moveToNext()) {
                        try {
                            File file = new File(query.getString(1));
                            long j = query.getLong(2);
                            long j2 = query.getLong(i3);
                            String string = query.getString(4);
                            cursor = query;
                            if (j <= kq7.w1(mfe.w0).r4.j1.f() * 1000) {
                                try {
                                    if (j2 <= kq7.w1(mfe.w0).r4.i1.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
                                        s62 s62Var = new s62();
                                        s62Var.b = file.getName();
                                        s62Var.f = file;
                                        String name = file.getName();
                                        String[] split = name.split("\\.");
                                        if (split.length > 1) {
                                            str = split[split.length - 1];
                                        } else {
                                            str = "?";
                                        }
                                        s62Var.d = str;
                                        s62Var.c = an.j0(file.length(), false, false);
                                        String lowerCase = name.toLowerCase();
                                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                            s62Var.e = file.getAbsolutePath();
                                        }
                                        ((ArrayList) this.P.h).add(s62Var);
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    Throwable th2 = th;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    throw th2;
                                }
                            }
                            query = cursor;
                            i3 = 3;
                        } catch (Throwable th3) {
                            th = th3;
                            cursor = query;
                        }
                    }
                    query.close();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            } else {
                c0(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) r62Var.h, new j62(this, (byte) 1));
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
        this.q0 = false;
        if (!this.h0) {
            this.h0 = true;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.MEDIA_BAD_REMOVAL");
            intentFilter.addAction("android.intent.action.MEDIA_CHECKING");
            intentFilter.addAction("android.intent.action.MEDIA_EJECT");
            intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
            intentFilter.addAction("android.intent.action.MEDIA_NOFS");
            intentFilter.addAction("android.intent.action.MEDIA_REMOVED");
            intentFilter.addAction("android.intent.action.MEDIA_SHARED");
            intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTABLE");
            intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
            intentFilter.addDataScheme("file");
            if (Build.VERSION.SDK_INT >= 33) {
                a.b.registerReceiver(this.v0, intentFilter, 4);
            } else {
                a.b.registerReceiver(this.v0, intentFilter);
            }
        }
        t4b E = this.d.k2.E();
        u4b a = E.a(0, 2131232517);
        a.N();
        a.H0 = new h40(this, (byte) 2);
        this.U = a;
        a.setSearchFieldHint(qo6.M0(2131745398, null));
        a.setContentDescription(qo6.M0(2131745398, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i4 = ord.d5;
        qsd.X(searchField, i4, krdVar);
        qsd.v(searchField, i4, krdVar);
        qsd.D(searchField, ord.Ge, krdVar);
        if (this.t0) {
            i2 = 2131232117;
        } else {
            i2 = 2131232116;
        }
        u4b a2 = E.a(6, i2);
        this.V = a2;
        a2.setContentDescription(qo6.M0(2131754887, null));
        a2.setVisibility(8);
        a.setVisibility(8);
        it4 it4Var = new it4(context, krdVar);
        this.b0 = it4Var;
        addView(it4Var);
        m62 m62Var = new m62(this, context, it4Var, krdVar);
        this.d0 = m62Var;
        addView(m62Var, tzg.c(-1.0f, -1));
        m62Var.setVisibility(8);
        m62Var.setOnTouchListener(new nde((byte) 1));
        n62 n62Var = new n62(this, context, krdVar, (byte) 0);
        this.O = n62Var;
        n62Var.setSectionsType(2);
        n62Var.setVerticalScrollBarEnabled(false);
        fm4 fm4Var = new fm4(an.M(56.0f), 0, n62Var);
        this.R = fm4Var;
        n62Var.setLayoutManager(fm4Var);
        n62Var.setClipToPadding(false);
        r62 r62Var2 = new r62(this, context);
        this.Q = r62Var2;
        n62Var.setAdapter(r62Var2);
        addView(n62Var, tzg.c(-1.0f, -1));
        n62Var.setVisibility(8);
        n62 n62Var2 = new n62(this, context, krdVar, (byte) 1);
        this.N = n62Var2;
        n62Var2.z1();
        setBlur3Capture(n62Var2);
        this.r = true;
        this.n = true;
        n62Var2.setSectionsType(2);
        n62Var2.setVerticalScrollBarEnabled(false);
        v52 v52Var = new v52(this, an.M(56.0f) + this.d.W.c, n62Var2, (byte) 1);
        this.T = v52Var;
        n62Var2.setLayoutManager(v52Var);
        n62Var2.setClipToPadding(false);
        n62Var2.setAdapter(this.P);
        addView(n62Var2, tzg.c(-1.0f, -1));
        this.S = new y62(this, context);
        n62Var2.setOnScrollListener(new x(this, (byte) 21));
        n62Var2.setOnItemClickListener(new co9(this) {
            public final z62 b;

            {
                this.b = this;
            }

            @Override
            public final void e(int i5, View view) {
                eq4 eq4Var;
                byte b = r2;
                z62 z62Var = this.b;
                switch (b) {
                    case 0:
                        z62Var.f0(i5, view);
                        return;
                    default:
                        gq4 gq4Var = z62Var.W;
                        gq4Var.P0(true);
                        y62 y62Var = z62Var.S;
                        ArrayList arrayList = gq4Var.i3;
                        if (arrayList.isEmpty()) {
                            eq4Var = gq4.n3[i5];
                        } else {
                            eq4Var = (eq4) arrayList.get(i5);
                        }
                        t42 t42Var2 = y62Var.b0.d;
                        ArrayList arrayList2 = y62Var.V;
                        if (!arrayList2.isEmpty()) {
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                if (eq4Var.b((eq4) arrayList2.get(i6))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(eq4Var);
                        t42Var2.k2.setSearchFilter(eq4Var);
                        t42Var2.k2.setSearchFieldText("");
                        y62Var.a0(null, null, true);
                        return;
                }
            }
        });
        n62Var2.setOnItemLongClickListener(new ue1(this, (byte) 17));
        gq4 gq4Var = new gq4(context, krdVar);
        this.W = gq4Var;
        gq4Var.setOnItemClickListener(new co9(this) {
            public final z62 b;

            {
                this.b = this;
            }

            @Override
            public final void e(int i5, View view) {
                eq4 eq4Var;
                byte b = r2;
                z62 z62Var = this.b;
                switch (b) {
                    case 0:
                        z62Var.f0(i5, view);
                        return;
                    default:
                        gq4 gq4Var2 = z62Var.W;
                        gq4Var2.P0(true);
                        y62 y62Var = z62Var.S;
                        ArrayList arrayList = gq4Var2.i3;
                        if (arrayList.isEmpty()) {
                            eq4Var = gq4.n3[i5];
                        } else {
                            eq4Var = (eq4) arrayList.get(i5);
                        }
                        t42 t42Var2 = y62Var.b0.d;
                        ArrayList arrayList2 = y62Var.V;
                        if (!arrayList2.isEmpty()) {
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                if (eq4Var.b((eq4) arrayList2.get(i6))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(eq4Var);
                        t42Var2.k2.setSearchFilter(eq4Var);
                        t42Var2.k2.setSearchFieldText("");
                        y62Var.a0(null, null, true);
                        return;
                }
            }
        });
        qsd.h(ord.b5, krdVar, gq4Var);
        addView(gq4Var, tzg.e(-1, 44, 48));
        gq4Var.setTranslationY(-an.M(44.0f));
        gq4Var.setVisibility(4);
        h0();
        o0();
        m0();
    }

    private int getTopForScroll() {
        n62 n62Var = this.N;
        View childAt = n62Var.getChildAt(0);
        pp9 J = n62Var.J(childAt);
        int i = -n62Var.getPaddingTop();
        if (J != null && J.b() == 0) {
            return childAt.getTop() + i;
        }
        return i;
    }

    @Override
    public final void A(boolean z) {
        int i;
        this.x0 = z;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.V.setVisibility(i);
        if (z) {
            o0();
        } else {
            this.U.setVisibility(8);
        }
    }

    @Override
    public final void I(int i) {
        int i2;
        if (i == 6) {
            pxa.I0 = !pxa.I0;
            SharedPreferences.Editor edit = kq7.g1().edit();
            edit.putBoolean("sortFilesByName", pxa.I0);
            edit.apply();
            this.t0 = pxa.I0;
            r62 r62Var = this.P;
            Collections.sort((ArrayList) r62Var.h, new j62(this, (byte) 1));
            if (this.g0 != null) {
                Collections.sort(r62Var.e, new j62(this, (byte) 0));
            }
            r62Var.f();
            if (this.t0) {
                i2 = 2131232117;
            } else {
                i2 = 2131232116;
            }
            this.V.setIcon(i2);
        }
    }

    @Override
    public final void L(int i, int i2) {
        boolean z;
        int M;
        int i3;
        t42 t42Var = this.d;
        n4b n4bVar = t42Var.k2;
        c42 c42Var = t42Var.B2;
        if (!n4bVar.Q && c42Var.J() <= an.M(20.0f)) {
            z = false;
        } else {
            z = true;
        }
        t42Var.M = !z;
        if (!z && c42Var.J() <= an.M(20.0f)) {
            if (t42Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            M = i3 - an.M(1.0f);
            if (M < 0) {
                M = 0;
            }
        } else {
            M = an.M(56.0f);
        }
        this.N.y1(0, M + t42Var.W.c, 0, this.f);
        ((FrameLayout.LayoutParams) this.W.getLayoutParams()).topMargin = t42Var.N0() + t42Var.W.c;
    }

    @Override
    public final void M() {
        r62 r62Var = this.P;
        if (r62Var != null) {
            r62Var.f();
        }
        y62 y62Var = this.S;
        if (y62Var != null) {
            y62Var.f();
        }
    }

    @Override
    public final void T(h42 h42Var) {
        this.j0.clear();
        this.l0.clear();
        this.S.V.clear();
        this.k0.clear();
        this.P.f.clear();
        h0();
        o0();
        m0();
        setHeaderTitle(qo6.M0(2131745213, null));
        this.T.g1(0, 0);
    }

    @Override
    public final void V() {
        this.N.E0(0);
    }

    @Override
    public final boolean W(final boolean z, final int i, int i2, final long j, final boolean z2) {
        int size = this.j0.size();
        HashMap hashMap = this.l0;
        if ((size == 0 && hashMap.size() == 0) || this.i0 == null || this.c0) {
            return false;
        }
        final ArrayList arrayList = new ArrayList();
        for (gp4 gp4Var : hashMap.keySet()) {
            arrayList.add((vh7) hashMap.get(gp4Var));
        }
        final ArrayList arrayList2 = new ArrayList(this.k0);
        t42 t42Var = this.d;
        CharSequence[] charSequenceArr = {t42Var.j0().getText()};
        final ArrayList Z = q57.e0(t42Var.Q2).Z(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return dl.Y(t42Var.Q2, t42Var.k0(), t42Var.f0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new qhe() {
            @Override
            public final void a(Object obj) {
                z62 z62Var = z62.this;
                z62Var.c0 = true;
                z62Var.i0.m(arrayList2, charSequence, Z, arrayList, z, i, j, z2, ((Long) obj).longValue());
                z62Var.d.V(true);
            }
        }, 0L);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    public final void c0(File file) {
        String str;
        File[] listFiles = file.listFiles();
        File k = hk4.k(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    c0(file2);
                } else if (!file2.equals(k)) {
                    s62 s62Var = new s62();
                    s62Var.b = file2.getName();
                    s62Var.f = file2;
                    String name = file2.getName();
                    String[] split = name.split("\\.");
                    if (split.length > 1) {
                        str = split[split.length - 1];
                    } else {
                        str = "?";
                    }
                    s62Var.d = str;
                    s62Var.c = an.j0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        s62Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.P.h).add(s62Var);
                }
            }
        }
    }

    public final boolean d0(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(hk4.F(file));
        if (file.length() != 0 && mimeTypeFromExtension != null && c4a.i.contains(mimeTypeFromExtension)) {
            if (file.length() > kq7.w1(mfe.w0).r4.i1.f()) {
                new x51(this.d.b, null).u(qo6.a0("TooLargeError", null, 2131743490, new Object[0]), qo6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(kq7.w1(mfe.w0).r4.i1.f() / 1024)), null).j();
                return false;
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
                i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
            } catch (Exception unused) {
                i = Integer.MAX_VALUE;
            }
            if (i <= kq7.w1(mfe.w0).r4.j1.f() * 1000) {
                return true;
            }
            new x51(this.d.b, null).u(qo6.a0("TooLongError", null, 2131743489, new Object[0]), qo6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(kq7.w1(mfe.w0).r4.j1.f())), null).j();
            return false;
        }
        new x51(this.d.b, null).u(qo6.a0("InvalidFormatError", null, 2131748823, new Object[0]), qo6.M0(2131751026, null), null).j();
        return false;
    }

    public final void f0(int i, View view) {
        Object O;
        boolean z;
        rx1 rx1Var;
        boolean z2;
        int i2;
        to9 adapter = this.N.getAdapter();
        r62 r62Var = this.P;
        if (adapter == r62Var) {
            O = r62Var.E(i);
        } else {
            y62 y62Var = this.S;
            O = y62Var.O(y62Var.S(i), y62Var.Q(i));
        }
        if (O instanceof s62) {
            s62 s62Var = (s62) O;
            File file = s62Var.f;
            if (Build.VERSION.SDK_INT >= 30) {
                z = Environment.isExternalStorageManager();
            } else {
                z = false;
            }
            String str = null;
            o35 o35Var = null;
            if (!a41.b && (((i2 = s62Var.a) == 2131231080 || i2 == 2131231078) && !z)) {
                t42 t42Var = this.d;
                c42 c42Var = t42Var.B2;
                krd krdVar = t42Var.a;
                int i3 = t42Var.Q2;
                if (t42Var.O2 != null && t42Var.O0 - t42Var.P0 < 0) {
                    if (!kq7.w1(i3).T3() && kq7.w1(i3).r4.y1.f() > t42Var.P0) {
                        new x51(c42Var, krdVar).f(kq7.w1(i3).r4.y1.f(), new pt0(t42Var, (byte) 8)).j();
                        return;
                    } else {
                        ayb.v(null, 2131743489, new x51(c42Var, krdVar), krdVar);
                        return;
                    }
                }
                this.i0.D();
                return;
            } else if (file == null) {
                int i4 = s62Var.a;
                if (i4 == 2131231077) {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    e eVar = this.d.n1;
                    if (eVar instanceof rx1) {
                        rx1Var = (rx1) eVar;
                    } else {
                        rx1Var = null;
                    }
                    dr drVar = new dr((byte) 5);
                    if (s35.n != null) {
                        o35Var = s35.n.d;
                    }
                    drVar.q(o35Var, new uz1((byte) 8));
                    j17 j17Var = (j17) drVar.f;
                    if (rx1Var != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    bq8 bq8Var = new bq8(0, j17Var, hashMap, arrayList, 0, z2, rx1Var, false);
                    bq8Var.p0 = true;
                    bq8Var.w0 = new ta7(this, hashMap, arrayList);
                    bq8Var.s0(this.n0, false);
                    e eVar2 = this.d.n1;
                    if (eVar2 != null) {
                        eVar2.presentFragment(bq8Var);
                    } else {
                        e R = LaunchActivity.R();
                        if (R != null) {
                            R.presentFragment(bq8Var);
                        }
                    }
                    this.d.V(true);
                    return;
                } else if (i4 == 2131231079) {
                    p62 p62Var = this.i0;
                    if (p62Var != null) {
                        p62Var.Y();
                        return;
                    }
                    return;
                } else {
                    int topForScroll = getTopForScroll();
                    j0();
                    q62 q62Var = (q62) kl4.n(1, this.P.f);
                    setHeaderTitle(q62Var.b);
                    File file2 = q62Var.a;
                    if (file2 != null) {
                        g0(file2);
                    } else {
                        h0();
                    }
                    o0();
                    this.T.g1(0, topForScroll);
                    k0(2);
                    return;
                }
            } else if (file.isDirectory()) {
                ?? obj = new Object();
                View childAt = this.N.getChildAt(0);
                pp9 J = this.N.J(childAt);
                if (J != null) {
                    J.b();
                    childAt.getTop();
                    obj.a = this.g0;
                    if (getHeaderTitle() != null) {
                        str = getHeaderTitle().toString();
                    }
                    obj.b = str;
                    j0();
                    this.P.f.add(obj);
                    if (!g0(file)) {
                        this.P.f.remove((Object) obj);
                        return;
                    }
                    k0(1);
                    setHeaderTitle(s62Var.b);
                    return;
                }
                return;
            } else {
                i0(view, s62Var);
                return;
            }
        }
        i0(view, O);
    }

    public final boolean g0(File file) {
        File file2;
        r62 r62Var;
        String str;
        this.f0 = false;
        boolean canRead = file.canRead();
        n62 n62Var = this.N;
        String str2 = null;
        r62 r62Var2 = this.P;
        if (!canRead) {
            if ((file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) || file.getAbsolutePath().startsWith("/sdcard") || file.getAbsolutePath().startsWith("/mnt/sdcard")) && !Environment.getExternalStorageState().equals("mounted") && !Environment.getExternalStorageState().equals("mounted_ro")) {
                this.g0 = file;
                r62Var2.e.clear();
                Environment.getExternalStorageState();
                an.y(n62Var);
                this.m0 = true;
                r62Var2.f();
                return true;
            }
            l0(qo6.M0(2131754706, null));
            return false;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                l0(qo6.M0(2131743328, null));
                return false;
            }
            this.g0 = file;
            ArrayList arrayList = r62Var2.e;
            ArrayList arrayList2 = r62Var2.f;
            ArrayList arrayList3 = r62Var2.e;
            arrayList.clear();
            File k = hk4.k(6);
            int i = 0;
            while (i < listFiles.length) {
                File file3 = listFiles[i];
                if (file3.getName().indexOf(46) == 0 || file3.equals(k)) {
                    r62Var = r62Var2;
                } else {
                    s62 s62Var = new s62();
                    s62Var.b = file3.getName();
                    s62Var.f = file3;
                    if (file3.isDirectory()) {
                        s62Var.a = 2131231076;
                        s62Var.c = qo6.M0(2131750603, str2);
                        r62Var = r62Var2;
                    } else {
                        this.f0 = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        if (split.length > 1) {
                            str = split[split.length - 1];
                        } else {
                            str = "?";
                        }
                        s62Var.d = str;
                        r62Var = r62Var2;
                        s62Var.c = an.j0(file3.length(), false, false);
                        String lowerCase = name.toLowerCase();
                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                            s62Var.e = file3.getAbsolutePath();
                        }
                    }
                    arrayList3.add(s62Var);
                }
                i++;
                r62Var2 = r62Var;
                str2 = null;
            }
            r62 r62Var3 = r62Var2;
            s62 s62Var2 = new s62();
            s62Var2.b = "..";
            if (arrayList2.size() > 0) {
                File file4 = ((q62) w50.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    s62Var2.c = qo6.M0(2131750603, null);
                } else {
                    s62Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                s62Var2.c = qo6.M0(2131750603, null);
            }
            s62Var2.a = 2131231076;
            s62Var2.f = file2;
            arrayList3.add(0, s62Var2);
            if (this.g0 != null) {
                Collections.sort(r62Var3.e, new j62(this, (byte) 0));
            }
            o0();
            an.y(n62Var);
            this.m0 = true;
            int topForScroll = getTopForScroll();
            r62Var3.f();
            this.T.g1(0, topForScroll);
            return true;
        } catch (Exception e) {
            l0(e.getLocalizedMessage());
            return false;
        }
    }

    @Override
    public int getButtonsHideOffset() {
        return an.M(62.0f);
    }

    @Override
    public int getCurrentItemTop() {
        n62 n62Var = this.N;
        if (n62Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = n62Var.getChildAt(0);
        yn9 yn9Var = (yn9) n62Var.J(childAt);
        int y = ((((int) childAt.getY()) - this.d.W.c) - an.M(4.0f)) - an.M(8.0f);
        if (y > 0 && yn9Var != null && yn9Var.b() == 0) {
            i = y;
        }
        if (y < 0 || yn9Var == null || yn9Var.b() != 0) {
            y = i;
        }
        return an.M(13.0f) + y;
    }

    @Override
    public int getFirstOffset() {
        return an.M(5.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override
    public int getSelectedItemsCount() {
        return this.l0.size() + this.j0.size();
    }

    @Override
    public ArrayList<ssd> getThemeDescriptions() {
        ArrayList<ssd> arrayList = new ArrayList<>();
        arrayList.add(new ssd(this.U.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.d5));
        int i = ord.u5;
        n62 n62Var = this.N;
        arrayList.add(new ssd(n62Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(n62Var, 32, new Class[]{iva.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.V6));
        arrayList.add(new ssd(n62Var, 48, new Class[]{iva.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.U6));
        arrayList.add(new ssd(n62Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.c6));
        arrayList.add(new ssd(n62Var, 0, new Class[]{View.class}, ord.h0, (Drawable[]) null, (rsd) null, ord.X6));
        arrayList.add(new ssd(n62Var, 4, new Class[]{rxa.class}, new String[]{"nameTextView"}, (Drawable[]) null, (rsd) null, ord.A6));
        arrayList.add(new ssd(n62Var, 4, new Class[]{rxa.class}, new String[]{"dateTextView"}, (Drawable[]) null, (rsd) null, ord.u6));
        arrayList.add(new ssd(n62Var, 8192, new Class[]{rxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.c7));
        arrayList.add(new ssd(n62Var, 16384, new Class[]{rxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.e7));
        arrayList.add(new ssd(n62Var, 8, new Class[]{rxa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (rsd) null, ord.ij));
        arrayList.add(new ssd(n62Var, 40, new Class[]{rxa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (rsd) null, ord.jj));
        arrayList.add(new ssd(n62Var, 4, new Class[]{rxa.class}, new String[]{"extTextView"}, (Drawable[]) null, (rsd) null, ord.kj));
        return arrayList;
    }

    public final void h0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z62.h0():void");
    }

    @Override
    public final void i() {
        u4b u4bVar = this.U;
        if (u4bVar != null) {
            try {
                if (u4bVar.getSearchField() != null) {
                    u4bVar.getSearchField().setCursorColor(ord.u0(ord.d5, this.c));
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    public final boolean i0(android.view.View r22, java.lang.Object r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z62.i0(android.view.View, java.lang.Object):boolean");
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.d0);
        n62 n62Var = this.O;
        int indexOfChild = indexOfChild(n62Var);
        n62 n62Var2 = this.N;
        if (indexOfChild < indexOfChild(n62Var2)) {
            arrayList.add(n62Var);
            arrayList.add(n62Var2);
            return;
        }
        arrayList.add(n62Var2);
        arrayList.add(n62Var);
    }

    public final void j0() {
        View m;
        r62 r62Var = this.Q;
        r62Var.f.clear();
        ArrayList arrayList = r62Var.f;
        r62 r62Var2 = this.P;
        arrayList.addAll(r62Var2.f);
        ArrayList arrayList2 = r62Var.e;
        arrayList2.clear();
        arrayList2.addAll(r62Var2.e);
        ArrayList arrayList3 = (ArrayList) r62Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) r62Var2.h);
        r62Var.f();
        n62 n62Var = this.O;
        n62Var.setVisibility(0);
        n62 n62Var2 = this.N;
        n62Var.setPadding(n62Var2.getPaddingLeft(), n62Var2.getPaddingTop(), n62Var2.getPaddingRight(), n62Var2.getPaddingBottom());
        v52 v52Var = this.T;
        int K0 = v52Var.K0();
        if (K0 >= 0 && (m = v52Var.m(K0)) != null) {
            this.R.g1(K0, m.getTop() - n62Var.getPaddingTop());
        }
    }

    public final void k0(final int i) {
        n62 n62Var;
        final float M;
        ValueAnimator ofFloat;
        ValueAnimator valueAnimator = this.w0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.M = i;
        int i2 = 0;
        while (true) {
            int childCount = getChildCount();
            n62Var = this.N;
            if (i2 < childCount) {
                if (getChildAt(i2) == n62Var) {
                    break;
                }
                i2++;
            } else {
                i2 = 0;
                break;
            }
        }
        n62 n62Var2 = this.O;
        if (i == 1) {
            M = an.M(150.0f);
            n62Var2.setAlpha(1.0f);
            n62Var2.setScaleX(1.0f);
            n62Var2.setScaleY(1.0f);
            n62Var2.setTranslationX(0.0f);
            removeView(n62Var2);
            addView(n62Var2, i2);
            n62Var2.setVisibility(0);
            n62Var.setTranslationX(M);
            n62Var.setAlpha(0.0f);
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.w0 = ofFloat;
        } else {
            M = an.M(150.0f);
            n62Var.setAlpha(0.0f);
            n62Var.setScaleX(0.95f);
            n62Var.setScaleY(0.95f);
            n62Var2.setScaleX(1.0f);
            n62Var2.setScaleY(1.0f);
            n62Var2.setTranslationX(0.0f);
            n62Var2.setAlpha(1.0f);
            removeView(n62Var2);
            addView(n62Var2, i2 + 1);
            n62Var2.setVisibility(0);
            ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.w0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                z62 z62Var = z62.this;
                n62 n62Var3 = z62Var.N;
                n62 n62Var4 = z62Var.O;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                byte b = i;
                float f = M * floatValue;
                if (b == 1) {
                    n62Var3.setTranslationX(f);
                    n62Var3.setAlpha(1.0f - floatValue);
                    n62Var3.invalidate();
                    n62Var4.setAlpha(floatValue);
                    float f2 = (floatValue * 0.05f) + 0.95f;
                    n62Var4.setScaleX(f2);
                    n62Var4.setScaleY(f2);
                    return;
                }
                n62Var4.setTranslationX(f);
                n62Var4.setAlpha(Math.max(0.0f, 1.0f - floatValue));
                n62Var4.invalidate();
                n62Var3.setAlpha(floatValue);
                float f3 = (floatValue * 0.05f) + 0.95f;
                n62Var3.setScaleX(f3);
                n62Var3.setScaleY(f3);
                n62Var4.invalidate();
            }
        });
        this.w0.addListener(new k01(this, (byte) 19));
        ValueAnimator valueAnimator2 = this.w0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.w0.setInterpolator(d93.f);
        this.w0.start();
    }

    public final void l0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = qo6.M0(2131689472, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = str;
        w50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public final void m0() {
        to9 adapter = this.N.getAdapter();
        int i = 0;
        boolean z = true;
        y62 y62Var = this.S;
        if (adapter != y62Var ? this.P.b() != 1 : !(y62Var.s.isEmpty() && y62Var.T.isEmpty())) {
            z = false;
        }
        if (!z) {
            i = 8;
        }
        this.d0.setVisibility(i);
        n0();
    }

    public final void n0() {
        View childAt;
        m62 m62Var = this.d0;
        if (m62Var.getVisibility() != 0 || (childAt = this.N.getChildAt(0)) == null) {
            return;
        }
        float translationY = m62Var.getTranslationY();
        this.e0 = (childAt.getTop() + (m62Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        m62Var.setTranslationY(translationY);
    }

    public final void o0() {
        int i;
        u4b u4bVar = this.U;
        if (u4bVar != null && !u4bVar.w()) {
            if (this.x0 && (this.f0 || this.P.f.isEmpty())) {
                i = 0;
            } else {
                i = 8;
            }
            u4bVar.setVisibility(i);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        n0();
    }

    @Override
    public final int r() {
        return 1;
    }

    @Override
    public final boolean s() {
        r62 r62Var = this.P;
        if (r62Var.f.size() <= 0) {
            return false;
        }
        j0();
        q62 q62Var = (q62) kl4.n(1, r62Var.f);
        setHeaderTitle(q62Var.b);
        int topForScroll = getTopForScroll();
        File file = q62Var.a;
        if (file != null) {
            g0(file);
        } else {
            h0();
        }
        o0();
        this.T.g1(0, topForScroll);
        k0(2);
        return true;
    }

    public void setCanSelectOnlyImageFiles(boolean z) {
        this.o0 = z;
    }

    public void setDelegate(p62 p62Var) {
        this.i0 = p62Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.n0 = i;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    @Override
    public final void w() {
        try {
            if (this.h0) {
                a.b.unregisterReceiver(this.v0);
                this.h0 = false;
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        this.d.k2.y(true);
        t4b E = this.d.k2.E();
        E.removeView(this.V);
        E.removeView(this.U);
    }
}
