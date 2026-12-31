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
public final class y32 extends g12 {
    public byte M;
    public final m32 N;
    public final m32 O;
    public final q32 P;
    public final q32 Q;
    public final jg4 R;
    public final x32 S;
    public final u22 T;
    public final woa U;
    public final woa V;
    public final ak4 W;
    public AnimatorSet a0;
    public final zm4 b0;
    public boolean c0;
    public final l32 d0;
    public float e0;
    public boolean f0;
    public File g0;
    public boolean h0;
    public o32 i0;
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
    public final il v0;
    public ValueAnimator w0;
    public boolean x0;

    public y32(int i, s12 s12Var, wue wueVar, Context context) {
        super(s12Var, wueVar, context);
        boolean z;
        boolean z2;
        int i2;
        String str;
        this.h0 = false;
        this.j0 = new HashMap();
        this.k0 = new ArrayList();
        this.l0 = new HashMap();
        this.n0 = -1;
        this.r0 = -1;
        int i3 = 3;
        this.v0 = new il(this, (byte) 3);
        q32 q32Var = new q32(this, context);
        this.P = q32Var;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.p0 = z;
        int i4 = 2;
        if (i == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.u0 = z2;
        this.t0 = oia.I0;
        int i5 = 4;
        try {
            if (z2) {
                try {
                    Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data", "duration", "_size", "mime_type"}, "is_music != 0", null, "date_added DESC");
                    while (query.moveToNext()) {
                        File file = new File(query.getString(1));
                        long j = query.getLong(i4);
                        long j2 = query.getLong(i3);
                        String string = query.getString(i5);
                        if (j <= gg7.w1(zhf.w0).r4.k1.f() * 1000 && j2 <= gg7.w1(zhf.w0).r4.j1.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
                            r32 r32Var = new r32();
                            r32Var.b = file.getName();
                            r32Var.f = file;
                            String name = file.getName();
                            String[] split = name.split("\\.");
                            if (split.length > 1) {
                                str = split[split.length - 1];
                            } else {
                                str = "?";
                            }
                            r32Var.d = str;
                            r32Var.c = pm.j0(file.length(), false, false);
                            String lowerCase = name.toLowerCase();
                            if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                r32Var.e = file.getAbsolutePath();
                            }
                            ((ArrayList) this.P.h).add(r32Var);
                        }
                        i3 = 3;
                        i4 = 2;
                        i5 = 4;
                    }
                    query.close();
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            } else {
                c0(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) q32Var.h, new i32(this, (byte) 1));
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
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
        voa E = this.d.k2.E();
        woa a = E.a(0, 2131232517);
        a.O();
        a.H0 = new n30(this, (byte) 2);
        this.U = a;
        a.setSearchFieldHint(rf6.M0(2131745365, null));
        a.setContentDescription(rf6.M0(2131745365, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i6 = ave.d5;
        bwe.X(searchField, i6, wueVar);
        bwe.v(searchField, i6, wueVar);
        bwe.D(searchField, ave.Ge, wueVar);
        if (this.t0) {
            i2 = 2131232117;
        } else {
            i2 = 2131232116;
        }
        woa a2 = E.a(6, i2);
        this.V = a2;
        a2.setContentDescription(rf6.M0(2131754887, null));
        a2.setVisibility(8);
        a.setVisibility(8);
        zm4 zm4Var = new zm4(context, wueVar);
        this.b0 = zm4Var;
        addView(zm4Var);
        l32 l32Var = new l32(this, context, zm4Var, wueVar, (byte) 0);
        this.d0 = l32Var;
        addView(l32Var, g2i.c(-1.0f, -1));
        l32Var.setVisibility(8);
        l32Var.setOnTouchListener(new bgf((byte) 1));
        m32 m32Var = new m32(this, context, wueVar, (byte) 0);
        this.O = m32Var;
        m32Var.setSectionsType(2);
        m32Var.setVerticalScrollBarEnabled(false);
        jg4 jg4Var = new jg4(pm.M(56.0f), 0, m32Var);
        this.R = jg4Var;
        m32Var.setLayoutManager(jg4Var);
        m32Var.setClipToPadding(false);
        q32 q32Var2 = new q32(this, context);
        this.Q = q32Var2;
        m32Var.setAdapter(q32Var2);
        addView(m32Var, g2i.c(-1.0f, -1));
        m32Var.setVisibility(8);
        m32 m32Var2 = new m32(this, context, wueVar, (byte) 1);
        this.N = m32Var2;
        m32Var2.z1();
        setBlur3Capture(m32Var2);
        this.r = true;
        this.n = true;
        m32Var2.setSectionsType(2);
        m32Var2.setVerticalScrollBarEnabled(false);
        u22 u22Var = new u22(this, pm.M(56.0f) + this.d.W.c, m32Var2, (byte) 1);
        this.T = u22Var;
        m32Var2.setLayoutManager(u22Var);
        m32Var2.setClipToPadding(false);
        m32Var2.setAdapter(this.P);
        addView(m32Var2, g2i.c(-1.0f, -1));
        this.S = new x32(this, context);
        m32Var2.setOnScrollListener(new x(this, (byte) 21));
        m32Var2.setOnItemClickListener(new fb9(this) {
            public final y32 b;

            {
                this.b = this;
            }

            @Override
            public final void f(int i7, View view) {
                yj4 yj4Var;
                byte b = r2;
                y32 y32Var = this.b;
                switch (b) {
                    case 0:
                        y32Var.e0(i7, view);
                        return;
                    default:
                        ak4 ak4Var = y32Var.W;
                        ak4Var.P0(true);
                        x32 x32Var = y32Var.S;
                        ArrayList arrayList = ak4Var.i3;
                        if (arrayList.isEmpty()) {
                            yj4Var = ak4.n3[i7];
                        } else {
                            yj4Var = (yj4) arrayList.get(i7);
                        }
                        s12 s12Var2 = x32Var.b0.d;
                        ArrayList arrayList2 = x32Var.V;
                        if (!arrayList2.isEmpty()) {
                            for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                                if (yj4Var.b((yj4) arrayList2.get(i8))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(yj4Var);
                        s12Var2.k2.setSearchFilter(yj4Var);
                        s12Var2.k2.setSearchFieldText("");
                        x32Var.a0(null, null, true);
                        return;
                }
            }
        });
        m32Var2.setOnItemLongClickListener(new xc1(this, (byte) 17));
        ak4 ak4Var = new ak4(context, wueVar);
        this.W = ak4Var;
        ak4Var.setOnItemClickListener(new fb9(this) {
            public final y32 b;

            {
                this.b = this;
            }

            @Override
            public final void f(int i7, View view) {
                yj4 yj4Var;
                byte b = r2;
                y32 y32Var = this.b;
                switch (b) {
                    case 0:
                        y32Var.e0(i7, view);
                        return;
                    default:
                        ak4 ak4Var2 = y32Var.W;
                        ak4Var2.P0(true);
                        x32 x32Var = y32Var.S;
                        ArrayList arrayList = ak4Var2.i3;
                        if (arrayList.isEmpty()) {
                            yj4Var = ak4.n3[i7];
                        } else {
                            yj4Var = (yj4) arrayList.get(i7);
                        }
                        s12 s12Var2 = x32Var.b0.d;
                        ArrayList arrayList2 = x32Var.V;
                        if (!arrayList2.isEmpty()) {
                            for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                                if (yj4Var.b((yj4) arrayList2.get(i8))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(yj4Var);
                        s12Var2.k2.setSearchFilter(yj4Var);
                        s12Var2.k2.setSearchFieldText("");
                        x32Var.a0(null, null, true);
                        return;
                }
            }
        });
        bwe.h(ave.b5, wueVar, ak4Var);
        addView(ak4Var, g2i.e(-1, 44, 48));
        ak4Var.setTranslationY(-pm.M(44.0f));
        ak4Var.setVisibility(4);
        g0();
        n0();
        l0();
    }

    private int getTopForScroll() {
        m32 m32Var = this.N;
        View childAt = m32Var.getChildAt(0);
        rc9 J = m32Var.J(childAt);
        int i = -m32Var.getPaddingTop();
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
            n0();
        } else {
            this.U.setVisibility(8);
        }
    }

    @Override
    public final void I(int i) {
        int i2;
        if (i == 6) {
            oia.I0 = !oia.I0;
            SharedPreferences.Editor edit = gg7.g1().edit();
            edit.putBoolean("sortFilesByName", oia.I0);
            edit.apply();
            this.t0 = oia.I0;
            q32 q32Var = this.P;
            Collections.sort((ArrayList) q32Var.h, new i32(this, (byte) 1));
            if (this.g0 != null) {
                Collections.sort(q32Var.e, new i32(this, (byte) 0));
            }
            q32Var.f();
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
        s12 s12Var = this.d;
        poa poaVar = s12Var.k2;
        c12 c12Var = s12Var.B2;
        if (!poaVar.Q && c12Var.J() <= pm.M(20.0f)) {
            z = false;
        } else {
            z = true;
        }
        s12Var.M = !z;
        if (!z && c12Var.J() <= pm.M(20.0f)) {
            if (s12Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            M = i3 - pm.M(1.0f);
            if (M < 0) {
                M = 0;
            }
        } else {
            M = pm.M(56.0f);
        }
        this.N.y1(0, M + s12Var.W.c, 0, this.f);
        ((FrameLayout.LayoutParams) this.W.getLayoutParams()).topMargin = s12Var.N0() + s12Var.W.c;
    }

    @Override
    public final void M() {
        q32 q32Var = this.P;
        if (q32Var != null) {
            q32Var.f();
        }
        x32 x32Var = this.S;
        if (x32Var != null) {
            x32Var.f();
        }
    }

    @Override
    public final void T(g12 g12Var) {
        this.j0.clear();
        this.l0.clear();
        this.S.V.clear();
        this.k0.clear();
        this.P.f.clear();
        g0();
        n0();
        l0();
        setHeaderTitle(rf6.M0(2131745180, null));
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
        for (bj4 bj4Var : hashMap.keySet()) {
            arrayList.add((z77) hashMap.get(bj4Var));
        }
        final ArrayList arrayList2 = new ArrayList(this.k0);
        s12 s12Var = this.d;
        CharSequence[] charSequenceArr = {s12Var.i0().getText()};
        final ArrayList Z = cw6.e0(s12Var.Q2).Z(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return sk.Y(s12Var.Q2, s12Var.j0(), s12Var.e0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new yjf() {
            @Override
            public final void a(Object obj) {
                y32 y32Var = y32.this;
                y32Var.c0 = true;
                y32Var.i0.l(arrayList2, charSequence, Z, arrayList, z, i, j, z2, ((Long) obj).longValue());
                y32Var.d.V(true);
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
        File k = le4.k(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    c0(file2);
                } else if (!file2.equals(k)) {
                    r32 r32Var = new r32();
                    r32Var.b = file2.getName();
                    r32Var.f = file2;
                    String name = file2.getName();
                    String[] split = name.split("\\.");
                    if (split.length > 1) {
                        str = split[split.length - 1];
                    } else {
                        str = "?";
                    }
                    r32Var.d = str;
                    r32Var.c = pm.j0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        r32Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.P.h).add(r32Var);
                }
            }
        }
    }

    public final boolean d0(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(le4.F(file));
        if (file.length() != 0 && mimeTypeFromExtension != null && pq9.i.contains(mimeTypeFromExtension)) {
            if (file.length() > gg7.w1(zhf.w0).r4.j1.f()) {
                new j41(this.d.b, null).u(rf6.a0("TooLargeError", null, 2131743454, new Object[0]), rf6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(gg7.w1(zhf.w0).r4.j1.f() / 1024)), null).j();
                return false;
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
                i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
            } catch (Exception unused) {
                i = Integer.MAX_VALUE;
            }
            if (i <= gg7.w1(zhf.w0).r4.k1.f() * 1000) {
                return true;
            }
            new j41(this.d.b, null).u(rf6.a0("TooLongError", null, 2131743453, new Object[0]), rf6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(gg7.w1(zhf.w0).r4.k1.f())), null).j();
            return false;
        }
        new j41(this.d.b, null).u(rf6.a0("InvalidFormatError", null, 2131748823, new Object[0]), rf6.M0(2131751026, null), null).j();
        return false;
    }

    public final void e0(int i, View view) {
        Object O;
        boolean z;
        wu1 wu1Var;
        boolean z2;
        int i2;
        vb9 adapter = this.N.getAdapter();
        q32 q32Var = this.P;
        if (adapter == q32Var) {
            O = q32Var.E(i);
        } else {
            x32 x32Var = this.S;
            O = x32Var.O(x32Var.S(i), x32Var.Q(i));
        }
        if (O instanceof r32) {
            r32 r32Var = (r32) O;
            File file = r32Var.f;
            if (Build.VERSION.SDK_INT >= 30) {
                z = Environment.isExternalStorageManager();
            } else {
                z = false;
            }
            String str = null;
            yw4 yw4Var = null;
            if (!n21.b && (((i2 = r32Var.a) == 2131231080 || i2 == 2131231078) && !z)) {
                s12 s12Var = this.d;
                c12 c12Var = s12Var.B2;
                wue wueVar = s12Var.a;
                int i3 = s12Var.Q2;
                if (s12Var.O2 != null && s12Var.O0 - s12Var.P0 < 0) {
                    if (!gg7.w1(i3).R3() && gg7.w1(i3).r4.z1.f() > s12Var.P0) {
                        new j41(c12Var, wueVar).f(gg7.w1(i3).r4.z1.f(), new is0(s12Var, (byte) 8)).j();
                        return;
                    } else {
                        loa.v(null, 2131743453, new j41(c12Var, wueVar), wueVar);
                        return;
                    }
                }
                this.i0.E();
                return;
            } else if (file == null) {
                int i4 = r32Var.a;
                if (i4 == 2131231077) {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    e eVar = this.d.n1;
                    if (eVar instanceof wu1) {
                        wu1Var = (wu1) eVar;
                    } else {
                        wu1Var = null;
                    }
                    sq sqVar = new sq((byte) 6);
                    if (cx4.n != null) {
                        yw4Var = cx4.n.d;
                    }
                    sqVar.t(yw4Var, new zw1((byte) 8));
                    ur6 ur6Var = (ur6) sqVar.f;
                    if (wu1Var != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    pe8 pe8Var = new pe8(0, ur6Var, hashMap, arrayList, 0, z2, wu1Var, false);
                    pe8Var.p0 = true;
                    pe8Var.w0 = new f17(this, hashMap, arrayList);
                    pe8Var.r0(this.n0, false);
                    e eVar2 = this.d.n1;
                    if (eVar2 != null) {
                        eVar2.presentFragment(pe8Var);
                    } else {
                        e R = LaunchActivity.R();
                        if (R != null) {
                            R.presentFragment(pe8Var);
                        }
                    }
                    this.d.V(true);
                    return;
                } else if (i4 == 2131231079) {
                    o32 o32Var = this.i0;
                    if (o32Var != null) {
                        o32Var.Z();
                        return;
                    }
                    return;
                } else {
                    int topForScroll = getTopForScroll();
                    i0();
                    p32 p32Var = (p32) of4.o(1, this.P.f);
                    setHeaderTitle(p32Var.b);
                    File file2 = p32Var.a;
                    if (file2 != null) {
                        f0(file2);
                    } else {
                        g0();
                    }
                    n0();
                    this.T.g1(0, topForScroll);
                    j0(2);
                    return;
                }
            } else if (file.isDirectory()) {
                ?? obj = new Object();
                View childAt = this.N.getChildAt(0);
                rc9 J = this.N.J(childAt);
                if (J != null) {
                    J.b();
                    childAt.getTop();
                    obj.a = this.g0;
                    if (getHeaderTitle() != null) {
                        str = getHeaderTitle().toString();
                    }
                    obj.b = str;
                    i0();
                    this.P.f.add(obj);
                    if (!f0(file)) {
                        this.P.f.remove((Object) obj);
                        return;
                    }
                    j0(1);
                    setHeaderTitle(r32Var.b);
                    return;
                }
                return;
            } else {
                h0(view, r32Var);
                return;
            }
        }
        h0(view, O);
    }

    public final boolean f0(File file) {
        File file2;
        q32 q32Var;
        String str;
        this.f0 = false;
        boolean canRead = file.canRead();
        m32 m32Var = this.N;
        String str2 = null;
        q32 q32Var2 = this.P;
        if (!canRead) {
            if ((file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) || file.getAbsolutePath().startsWith("/sdcard") || file.getAbsolutePath().startsWith("/mnt/sdcard")) && !Environment.getExternalStorageState().equals("mounted") && !Environment.getExternalStorageState().equals("mounted_ro")) {
                this.g0 = file;
                q32Var2.e.clear();
                Environment.getExternalStorageState();
                pm.y(m32Var);
                this.m0 = true;
                q32Var2.f();
                return true;
            }
            k0(rf6.M0(2131754706, null));
            return false;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                k0(rf6.M0(2131743292, null));
                return false;
            }
            this.g0 = file;
            ArrayList arrayList = q32Var2.e;
            ArrayList arrayList2 = q32Var2.f;
            ArrayList arrayList3 = q32Var2.e;
            arrayList.clear();
            File k = le4.k(6);
            int i = 0;
            while (i < listFiles.length) {
                File file3 = listFiles[i];
                if (file3.getName().indexOf(46) == 0 || file3.equals(k)) {
                    q32Var = q32Var2;
                } else {
                    r32 r32Var = new r32();
                    r32Var.b = file3.getName();
                    r32Var.f = file3;
                    if (file3.isDirectory()) {
                        r32Var.a = 2131231076;
                        r32Var.c = rf6.M0(2131750603, str2);
                        q32Var = q32Var2;
                    } else {
                        this.f0 = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        if (split.length > 1) {
                            str = split[split.length - 1];
                        } else {
                            str = "?";
                        }
                        r32Var.d = str;
                        q32Var = q32Var2;
                        r32Var.c = pm.j0(file3.length(), false, false);
                        String lowerCase = name.toLowerCase();
                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                            r32Var.e = file3.getAbsolutePath();
                        }
                    }
                    arrayList3.add(r32Var);
                }
                i++;
                q32Var2 = q32Var;
                str2 = null;
            }
            q32 q32Var3 = q32Var2;
            r32 r32Var2 = new r32();
            r32Var2.b = "..";
            if (arrayList2.size() > 0) {
                File file4 = ((p32) c50.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    r32Var2.c = rf6.M0(2131750603, null);
                } else {
                    r32Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                r32Var2.c = rf6.M0(2131750603, null);
            }
            r32Var2.a = 2131231076;
            r32Var2.f = file2;
            arrayList3.add(0, r32Var2);
            if (this.g0 != null) {
                Collections.sort(q32Var3.e, new i32(this, (byte) 0));
            }
            n0();
            pm.y(m32Var);
            this.m0 = true;
            int topForScroll = getTopForScroll();
            q32Var3.f();
            this.T.g1(0, topForScroll);
            return true;
        } catch (Exception e) {
            k0(e.getLocalizedMessage());
            return false;
        }
    }

    public final void g0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y32.g0():void");
    }

    @Override
    public int getButtonsHideOffset() {
        return pm.M(62.0f);
    }

    @Override
    public int getCurrentItemTop() {
        m32 m32Var = this.N;
        if (m32Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = m32Var.getChildAt(0);
        bb9 bb9Var = (bb9) m32Var.J(childAt);
        int y = ((((int) childAt.getY()) - this.d.W.c) - pm.M(4.0f)) - pm.M(8.0f);
        if (y > 0 && bb9Var != null && bb9Var.b() == 0) {
            i = y;
        }
        if (y < 0 || bb9Var == null || bb9Var.b() != 0) {
            y = i;
        }
        return pm.M(13.0f) + y;
    }

    @Override
    public int getFirstOffset() {
        return pm.M(5.0f) + getListTopPadding();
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
    public ArrayList<dwe> getThemeDescriptions() {
        ArrayList<dwe> arrayList = new ArrayList<>();
        arrayList.add(new dwe(this.U.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.d5));
        int i = ave.u5;
        m32 m32Var = this.N;
        arrayList.add(new dwe(m32Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(m32Var, 32, new Class[]{iga.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.V6));
        arrayList.add(new dwe(m32Var, 48, new Class[]{iga.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.U6));
        arrayList.add(new dwe(m32Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.c6));
        arrayList.add(new dwe(m32Var, 0, new Class[]{View.class}, ave.h0, (Drawable[]) null, (cwe) null, ave.X6));
        arrayList.add(new dwe(m32Var, 4, new Class[]{qia.class}, new String[]{"nameTextView"}, (Drawable[]) null, (cwe) null, ave.A6));
        arrayList.add(new dwe(m32Var, 4, new Class[]{qia.class}, new String[]{"dateTextView"}, (Drawable[]) null, (cwe) null, ave.u6));
        arrayList.add(new dwe(m32Var, 8192, new Class[]{qia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.c7));
        arrayList.add(new dwe(m32Var, 16384, new Class[]{qia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.e7));
        arrayList.add(new dwe(m32Var, 8, new Class[]{qia.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (cwe) null, ave.ij));
        arrayList.add(new dwe(m32Var, 40, new Class[]{qia.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (cwe) null, ave.jj));
        arrayList.add(new dwe(m32Var, 4, new Class[]{qia.class}, new String[]{"extTextView"}, (Drawable[]) null, (cwe) null, ave.kj));
        return arrayList;
    }

    public final boolean h0(android.view.View r22, java.lang.Object r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y32.h0(android.view.View, java.lang.Object):boolean");
    }

    @Override
    public final void i() {
        woa woaVar = this.U;
        if (woaVar != null) {
            try {
                if (woaVar.getSearchField() != null) {
                    woaVar.getSearchField().setCursorColor(ave.u0(ave.d5, this.c));
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    public final void i0() {
        View m;
        q32 q32Var = this.Q;
        q32Var.f.clear();
        ArrayList arrayList = q32Var.f;
        q32 q32Var2 = this.P;
        arrayList.addAll(q32Var2.f);
        ArrayList arrayList2 = q32Var.e;
        arrayList2.clear();
        arrayList2.addAll(q32Var2.e);
        ArrayList arrayList3 = (ArrayList) q32Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) q32Var2.h);
        q32Var.f();
        m32 m32Var = this.O;
        m32Var.setVisibility(0);
        m32 m32Var2 = this.N;
        m32Var.setPadding(m32Var2.getPaddingLeft(), m32Var2.getPaddingTop(), m32Var2.getPaddingRight(), m32Var2.getPaddingBottom());
        u22 u22Var = this.T;
        int K0 = u22Var.K0();
        if (K0 >= 0 && (m = u22Var.m(K0)) != null) {
            this.R.g1(K0, m.getTop() - m32Var.getPaddingTop());
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.d0);
        m32 m32Var = this.O;
        int indexOfChild = indexOfChild(m32Var);
        m32 m32Var2 = this.N;
        if (indexOfChild < indexOfChild(m32Var2)) {
            arrayList.add(m32Var);
            arrayList.add(m32Var2);
            return;
        }
        arrayList.add(m32Var2);
        arrayList.add(m32Var);
    }

    public final void j0(final int i) {
        m32 m32Var;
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
            m32Var = this.N;
            if (i2 < childCount) {
                if (getChildAt(i2) == m32Var) {
                    break;
                }
                i2++;
            } else {
                i2 = 0;
                break;
            }
        }
        m32 m32Var2 = this.O;
        if (i == 1) {
            M = pm.M(150.0f);
            m32Var2.setAlpha(1.0f);
            m32Var2.setScaleX(1.0f);
            m32Var2.setScaleY(1.0f);
            m32Var2.setTranslationX(0.0f);
            removeView(m32Var2);
            addView(m32Var2, i2);
            m32Var2.setVisibility(0);
            m32Var.setTranslationX(M);
            m32Var.setAlpha(0.0f);
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.w0 = ofFloat;
        } else {
            M = pm.M(150.0f);
            m32Var.setAlpha(0.0f);
            m32Var.setScaleX(0.95f);
            m32Var.setScaleY(0.95f);
            m32Var2.setScaleX(1.0f);
            m32Var2.setScaleY(1.0f);
            m32Var2.setTranslationX(0.0f);
            m32Var2.setAlpha(1.0f);
            removeView(m32Var2);
            addView(m32Var2, i2 + 1);
            m32Var2.setVisibility(0);
            ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.w0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                y32 y32Var = y32.this;
                m32 m32Var3 = y32Var.N;
                m32 m32Var4 = y32Var.O;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                byte b = i;
                float f = M * floatValue;
                if (b == 1) {
                    m32Var3.setTranslationX(f);
                    m32Var3.setAlpha(1.0f - floatValue);
                    m32Var3.invalidate();
                    m32Var4.setAlpha(floatValue);
                    float f2 = (floatValue * 0.05f) + 0.95f;
                    m32Var4.setScaleX(f2);
                    m32Var4.setScaleY(f2);
                    return;
                }
                m32Var4.setTranslationX(f);
                m32Var4.setAlpha(Math.max(0.0f, 1.0f - floatValue));
                m32Var4.invalidate();
                m32Var3.setAlpha(floatValue);
                float f3 = (floatValue * 0.05f) + 0.95f;
                m32Var3.setScaleX(f3);
                m32Var3.setScaleY(f3);
                m32Var4.invalidate();
            }
        });
        this.w0.addListener(new hz0(this, (byte) 18));
        ValueAnimator valueAnimator2 = this.w0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.w0.setInterpolator(t43.f);
        this.w0.start();
    }

    public final void k0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = rf6.M0(2131689472, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = str;
        c50.v(null, 2131747363, alertDialog$Builder, null);
    }

    public final void l0() {
        vb9 adapter = this.N.getAdapter();
        int i = 0;
        boolean z = true;
        x32 x32Var = this.S;
        if (adapter != x32Var ? this.P.b() != 1 : !(x32Var.s.isEmpty() && x32Var.T.isEmpty())) {
            z = false;
        }
        if (!z) {
            i = 8;
        }
        this.d0.setVisibility(i);
        m0();
    }

    public final void m0() {
        View childAt;
        l32 l32Var = this.d0;
        if (l32Var.getVisibility() != 0 || (childAt = this.N.getChildAt(0)) == null) {
            return;
        }
        float translationY = l32Var.getTranslationY();
        this.e0 = (childAt.getTop() + (l32Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        l32Var.setTranslationY(translationY);
    }

    public final void n0() {
        int i;
        woa woaVar = this.U;
        if (woaVar != null && !woaVar.w()) {
            if (this.x0 && (this.f0 || this.P.f.isEmpty())) {
                i = 0;
            } else {
                i = 8;
            }
            woaVar.setVisibility(i);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m0();
    }

    @Override
    public final int r() {
        return 1;
    }

    @Override
    public final boolean s() {
        q32 q32Var = this.P;
        if (q32Var.f.size() <= 0) {
            return false;
        }
        i0();
        p32 p32Var = (p32) of4.o(1, q32Var.f);
        setHeaderTitle(p32Var.b);
        int topForScroll = getTopForScroll();
        File file = p32Var.a;
        if (file != null) {
            f0(file);
        } else {
            g0();
        }
        n0();
        this.T.g1(0, topForScroll);
        j0(2);
        return true;
    }

    public void setCanSelectOnlyImageFiles(boolean z) {
        this.o0 = z;
    }

    public void setDelegate(o32 o32Var) {
        this.i0 = o32Var;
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
            qe4.g(e, true);
        }
        this.d.k2.y(true);
        voa E = this.d.k2.E();
        E.removeView(this.V);
        E.removeView(this.U);
    }
}
