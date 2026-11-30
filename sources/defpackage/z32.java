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
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class z32 extends k12 {
    public final y32 E;
    public final v22 F;
    public final r7 G;
    public final r7 H;
    public final vi4 I;
    public AnimatorSet J;
    public final ul4 K;
    public boolean L;
    public final m32 M;
    public float N;
    public boolean O;
    public File P;
    public boolean Q;
    public p32 R;
    public final HashMap S;
    public final ArrayList T;
    public final HashMap U;
    public boolean V;
    public int W;
    public boolean a0;
    public final boolean b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public final ak f0;
    public ValueAnimator g0;
    public byte n;
    public final n32 r;
    public final n32 s;
    public final r32 w;
    public final r32 x;
    public final ve4 y;

    public z32(int i, s12 s12Var, trb trbVar, Context context) {
        super(s12Var, trbVar, context);
        boolean z;
        boolean z2;
        int i2;
        Cursor cursor;
        String str;
        this.Q = false;
        this.S = new HashMap();
        this.T = new ArrayList();
        this.U = new HashMap();
        this.W = -1;
        int i3 = 3;
        this.f0 = new ak(this, (byte) 3);
        r32 r32Var = new r32(this, context);
        this.w = r32Var;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = z;
        if (i == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.e0 = z2;
        this.d0 = qia.I0;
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
                            if (j <= ef7.s1(wec.t0).l4.b1.f() * 1000) {
                                try {
                                    if (j2 <= ef7.s1(wec.t0).l4.a1.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
                                        s32 s32Var = new s32();
                                        s32Var.b = file.getName();
                                        s32Var.f = file;
                                        String name = file.getName();
                                        String[] split = name.split("\\.");
                                        if (split.length > 1) {
                                            str = split[split.length - 1];
                                        } else {
                                            str = "?";
                                        }
                                        s32Var.d = str;
                                        s32Var.c = hl.j0(file.length(), false, false);
                                        String lowerCase = name.toLowerCase();
                                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                            s32Var.e = file.getAbsolutePath();
                                        }
                                        ((ArrayList) this.w.h).add(s32Var);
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
                    ed4.g(e, true);
                }
            } else {
                O(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) r32Var.h, new j32(this, (byte) 1));
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
        this.c0 = false;
        if (!this.Q) {
            this.Q = true;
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
                a.b.registerReceiver(this.f0, intentFilter, 4);
            } else {
                a.b.registerReceiver(this.f0, intentFilter);
            }
        }
        r6 t = this.b.U2.t();
        r7 a = t.a(0, 2131232505);
        a.N();
        a.I = new q10(this, (byte) 2);
        this.G = a;
        a.setSearchFieldHint(xd6.M0(2131745556, null));
        a.setContentDescription(xd6.M0(2131745556, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i4 = xrb.j5;
        vsb.X(searchField, i4, trbVar);
        vsb.v(searchField, i4, trbVar);
        vsb.D(searchField, xrb.Me, trbVar);
        if (this.d0) {
            i2 = 2131232110;
        } else {
            i2 = 2131232109;
        }
        r7 a2 = t.a(6, i2);
        this.H = a2;
        a2.setContentDescription(xd6.M0(2131754887, null));
        ul4 ul4Var = new ul4(context, trbVar);
        this.K = ul4Var;
        addView(ul4Var);
        m32 m32Var = new m32(this, context, ul4Var, trbVar);
        this.M = m32Var;
        addView(m32Var, rwe.c(-1.0f, -1));
        m32Var.setVisibility(8);
        m32Var.setOnTouchListener(new e02((byte) 1));
        n32 n32Var = new n32(this, context, trbVar, (byte) 0);
        this.s = n32Var;
        n32Var.setSectionsType(2);
        n32Var.setVerticalScrollBarEnabled(false);
        ve4 ve4Var = new ve4(hl.M(56.0f), 0, n32Var);
        this.y = ve4Var;
        n32Var.setLayoutManager(ve4Var);
        n32Var.setClipToPadding(false);
        r32 r32Var2 = new r32(this, context);
        this.x = r32Var2;
        n32Var.setAdapter(r32Var2);
        addView(n32Var, rwe.c(-1.0f, -1));
        n32Var.setVisibility(8);
        n32 n32Var2 = new n32(this, context, trbVar, (byte) 1);
        this.r = n32Var2;
        n32Var2.u1();
        setBlur3Capture(n32Var2);
        this.d = n32Var2;
        this.h = true;
        this.f = true;
        n32Var2.setSectionsType(2);
        n32Var2.setVerticalScrollBarEnabled(false);
        v22 v22Var = new v22(this, hl.M(56.0f) + hl.m, n32Var2, (byte) 1);
        this.F = v22Var;
        n32Var2.setLayoutManager(v22Var);
        n32Var2.setClipToPadding(false);
        n32Var2.setAdapter(this.w);
        addView(n32Var2, rwe.c(-1.0f, -1));
        this.E = new y32(this, context);
        n32Var2.setOnScrollListener(new y(this, (byte) 19));
        n32Var2.setOnItemClickListener(new fa9(this) {
            public final z32 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i5, View view) {
                ti4 ti4Var;
                byte b = r2;
                z32 z32Var = this.b;
                switch (b) {
                    case 0:
                        z32Var.Q(i5, view);
                        return;
                    default:
                        vi4 vi4Var = z32Var.I;
                        vi4Var.L0(true);
                        y32 y32Var = z32Var.E;
                        ArrayList arrayList = vi4Var.f3;
                        if (arrayList.isEmpty()) {
                            ti4Var = vi4.k3[i5];
                        } else {
                            ti4Var = (ti4) arrayList.get(i5);
                        }
                        s12 s12Var2 = y32Var.Y.b;
                        ArrayList arrayList2 = y32Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                if (ti4Var.b((ti4) arrayList2.get(i6))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(ti4Var);
                        s12Var2.U2.setSearchFilter(ti4Var);
                        s12Var2.U2.setSearchFieldText("");
                        y32Var.a0(null, null, true);
                        return;
                }
            }
        });
        n32Var2.setOnItemLongClickListener(new ce1(this, (byte) 15));
        vi4 vi4Var = new vi4(context, trbVar);
        this.I = vi4Var;
        vi4Var.setOnItemClickListener(new fa9(this) {
            public final z32 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i5, View view) {
                ti4 ti4Var;
                byte b = r2;
                z32 z32Var = this.b;
                switch (b) {
                    case 0:
                        z32Var.Q(i5, view);
                        return;
                    default:
                        vi4 vi4Var2 = z32Var.I;
                        vi4Var2.L0(true);
                        y32 y32Var = z32Var.E;
                        ArrayList arrayList = vi4Var2.f3;
                        if (arrayList.isEmpty()) {
                            ti4Var = vi4.k3[i5];
                        } else {
                            ti4Var = (ti4) arrayList.get(i5);
                        }
                        s12 s12Var2 = y32Var.Y.b;
                        ArrayList arrayList2 = y32Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                if (ti4Var.b((ti4) arrayList2.get(i6))) {
                                    return;
                                }
                            }
                        }
                        arrayList2.add(ti4Var);
                        s12Var2.U2.setSearchFilter(ti4Var);
                        s12Var2.U2.setSearchFieldText("");
                        y32Var.a0(null, null, true);
                        return;
                }
            }
        });
        vsb.h(xrb.h5, trbVar, vi4Var);
        addView(vi4Var, rwe.e(-1, 44, 48));
        vi4Var.setTranslationY(-hl.M(44.0f));
        vi4Var.setVisibility(4);
        S();
        a0();
        Y();
    }

    private int getTopForScroll() {
        n32 n32Var = this.r;
        View childAt = n32Var.getChildAt(0);
        ub9 H = n32Var.H(childAt);
        int i = -n32Var.getPaddingTop();
        if (H != null && H.b() == 0) {
            return childAt.getTop() + i;
        }
        return i;
    }

    @Override
    public final void C(int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z32.C(int, int):void");
    }

    @Override
    public final void D() {
        r32 r32Var = this.w;
        if (r32Var != null) {
            r32Var.f();
        }
        y32 y32Var = this.E;
        if (y32Var != null) {
            y32Var.f();
        }
    }

    @Override
    public final void H(k12 k12Var) {
        this.S.clear();
        this.U.clear();
        this.E.S.clear();
        this.T.clear();
        this.w.f.clear();
        S();
        a0();
        Y();
        this.b.U2.setTitle(xd6.M0(2131745377, null));
        this.H.setVisibility(0);
        this.F.g1(0, 0);
    }

    @Override
    public final void J() {
        this.r.B0(0);
    }

    @Override
    public final boolean L(final boolean z, final int i, int i2, final long j, final boolean z2) {
        int size = this.S.size();
        HashMap hashMap = this.U;
        if ((size == 0 && hashMap.size() == 0) || this.R == null || this.L) {
            return false;
        }
        final ArrayList arrayList = new ArrayList();
        for (th4 th4Var : hashMap.keySet()) {
            arrayList.add((a77) hashMap.get(th4Var));
        }
        final ArrayList arrayList2 = new ArrayList(this.T);
        s12 s12Var = this.b;
        CharSequence[] charSequenceArr = {s12Var.V0().getText()};
        final ArrayList Y = qu6.d0(s12Var.G3).Y(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return jj.Y(s12Var.G3, s12Var.W0(), s12Var.S0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new ngc() {
            @Override
            public final void a(Object obj) {
                z32 z32Var = z32.this;
                z32Var.L = true;
                z32Var.R.k(arrayList2, charSequence, Y, arrayList, z, i, j, z2, ((Long) obj).longValue());
                z32Var.b.a(true);
            }
        }, 0L);
    }

    public final void O(File file) {
        String str;
        File[] listFiles = file.listFiles();
        File k = zc4.k(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    O(file2);
                } else if (!file2.equals(k)) {
                    s32 s32Var = new s32();
                    s32Var.b = file2.getName();
                    s32Var.f = file2;
                    String name = file2.getName();
                    String[] split = name.split("\\.");
                    if (split.length > 1) {
                        str = split[split.length - 1];
                    } else {
                        str = "?";
                    }
                    s32Var.d = str;
                    s32Var.c = hl.j0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        s32Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.w.h).add(s32Var);
                }
            }
        }
    }

    public final boolean P(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(zc4.E(file));
        if (file.length() != 0 && mimeTypeFromExtension != null && nq9.i.contains(mimeTypeFromExtension)) {
            if (file.length() > ef7.s1(wec.t0).l4.a1.f()) {
                new e31(this.b.c, null).u(xd6.a0("TooLargeError", null, 2131743688, new Object[0]), xd6.a0("ErrorRingtoneSizeTooBig", null, 2131751059, Integer.valueOf(ef7.s1(wec.t0).l4.a1.f() / 1024)), null).j();
                return false;
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
                i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
            } catch (Exception unused) {
                i = Integer.MAX_VALUE;
            }
            if (i <= ef7.s1(wec.t0).l4.b1.f() * 1000) {
                return true;
            }
            new e31(this.b.c, null).u(xd6.a0("TooLongError", null, 2131743687, new Object[0]), xd6.a0("ErrorRingtoneDurationTooLong", null, 2131751061, Integer.valueOf(ef7.s1(wec.t0).l4.b1.f())), null).j();
            return false;
        }
        new e31(this.b.c, null).u(xd6.a0("InvalidFormatError", null, 2131748927, new Object[0]), xd6.M0(2131751060, null), null).j();
        return false;
    }

    public final void Q(int i, View view) {
        Object O;
        boolean z;
        cv1 cv1Var;
        boolean z2;
        int i2;
        xa9 adapter = this.r.getAdapter();
        r32 r32Var = this.w;
        if (adapter == r32Var) {
            O = r32Var.E(i);
        } else {
            y32 y32Var = this.E;
            O = y32Var.O(y32Var.S(i), y32Var.Q(i));
        }
        if (O instanceof s32) {
            s32 s32Var = (s32) O;
            File file = s32Var.f;
            if (Build.VERSION.SDK_INT >= 30) {
                z = Environment.isExternalStorageManager();
            } else {
                z = false;
            }
            nv4 nv4Var = null;
            if (!g11.b && (((i2 = s32Var.a) == 2131231079 || i2 == 2131231077) && !z)) {
                s12 s12Var = this.b;
                f12 f12Var = s12Var.o3;
                int i3 = s12Var.G3;
                if (s12Var.E3 != null && s12Var.E1 - s12Var.F1 < 0) {
                    if (!ef7.s1(i3).M3() && ef7.s1(i3).l4.q1.f() > s12Var.F1) {
                        new e31(f12Var, s12Var.J0).f(ef7.s1(i3).l4.q1.f(), new vq0(s12Var, (byte) 5)).j();
                        return;
                    } else {
                        new e31(f12Var, s12Var.J0).t(xd6.M0(2131743687, null), s12Var.J0).j();
                        return;
                    }
                }
                this.R.y();
                return;
            } else if (file == null) {
                int i4 = s32Var.a;
                if (i4 == 2131231076) {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    e eVar = this.b.Z1;
                    if (eVar instanceof cv1) {
                        cv1Var = (cv1) eVar;
                    } else {
                        cv1Var = null;
                    }
                    ep epVar = new ep((byte) 4);
                    if (rv4.n != null) {
                        nv4Var = rv4.n.d;
                    }
                    epVar.q(nv4Var, new h22((byte) 5));
                    kq6 kq6Var = (kq6) epVar.f;
                    if (cv1Var != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    qc8 qc8Var = new qc8(0, kq6Var, hashMap, arrayList, 0, z2, cv1Var, false);
                    qc8Var.m0 = true;
                    qc8Var.t0 = new wz6(this, hashMap, arrayList);
                    qc8Var.j0(this.W, false);
                    e eVar2 = this.b.Z1;
                    if (eVar2 != null) {
                        eVar2.presentFragment(qc8Var);
                    } else {
                        e Q = LaunchActivity.Q();
                        if (Q != null) {
                            Q.presentFragment(qc8Var);
                        }
                    }
                    this.b.a(true);
                    return;
                } else if (i4 == 2131231078) {
                    p32 p32Var = this.R;
                    if (p32Var != null) {
                        p32Var.R();
                        return;
                    }
                    return;
                } else {
                    int topForScroll = getTopForScroll();
                    U();
                    q32 q32Var = (q32) se4.m(1, this.w.f);
                    this.b.U2.setTitle(q32Var.b);
                    File file2 = q32Var.a;
                    if (file2 != null) {
                        R(file2);
                    } else {
                        S();
                    }
                    a0();
                    this.F.g1(0, topForScroll);
                    V(2);
                    return;
                }
            } else if (file.isDirectory()) {
                ?? obj = new Object();
                View childAt = this.r.getChildAt(0);
                ub9 H = this.r.H(childAt);
                if (H != null) {
                    H.b();
                    childAt.getTop();
                    obj.a = this.P;
                    obj.b = this.b.U2.getTitle();
                    U();
                    this.w.f.add(obj);
                    if (!R(file)) {
                        this.w.f.remove((Object) obj);
                        return;
                    }
                    V(1);
                    this.b.U2.setTitle(s32Var.b);
                    return;
                }
                return;
            } else {
                T(view, s32Var);
                return;
            }
        }
        T(view, O);
    }

    public final boolean R(File file) {
        File file2;
        r32 r32Var;
        String str;
        this.O = false;
        boolean canRead = file.canRead();
        n32 n32Var = this.r;
        String str2 = null;
        r32 r32Var2 = this.w;
        if (!canRead) {
            if ((file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) || file.getAbsolutePath().startsWith("/sdcard") || file.getAbsolutePath().startsWith("/mnt/sdcard")) && !Environment.getExternalStorageState().equals("mounted") && !Environment.getExternalStorageState().equals("mounted_ro")) {
                this.P = file;
                r32Var2.e.clear();
                Environment.getExternalStorageState();
                hl.y(n32Var);
                this.V = true;
                r32Var2.f();
                return true;
            }
            W(xd6.M0(2131754706, null));
            return false;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                W(xd6.M0(2131743526, null));
                return false;
            }
            this.P = file;
            ArrayList arrayList = r32Var2.e;
            ArrayList arrayList2 = r32Var2.f;
            ArrayList arrayList3 = r32Var2.e;
            arrayList.clear();
            File k = zc4.k(6);
            int i = 0;
            while (i < listFiles.length) {
                File file3 = listFiles[i];
                if (file3.getName().indexOf(46) == 0 || file3.equals(k)) {
                    r32Var = r32Var2;
                } else {
                    s32 s32Var = new s32();
                    s32Var.b = file3.getName();
                    s32Var.f = file3;
                    if (file3.isDirectory()) {
                        s32Var.a = 2131231075;
                        s32Var.c = xd6.M0(2131750637, str2);
                        r32Var = r32Var2;
                    } else {
                        this.O = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        if (split.length > 1) {
                            str = split[split.length - 1];
                        } else {
                            str = "?";
                        }
                        s32Var.d = str;
                        r32Var = r32Var2;
                        s32Var.c = hl.j0(file3.length(), false, false);
                        String lowerCase = name.toLowerCase();
                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                            s32Var.e = file3.getAbsolutePath();
                        }
                    }
                    arrayList3.add(s32Var);
                }
                i++;
                r32Var2 = r32Var;
                str2 = null;
            }
            r32 r32Var3 = r32Var2;
            s32 s32Var2 = new s32();
            s32Var2.b = "..";
            if (arrayList2.size() > 0) {
                File file4 = ((q32) b00.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    s32Var2.c = xd6.M0(2131750637, null);
                } else {
                    s32Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                s32Var2.c = xd6.M0(2131750637, null);
            }
            s32Var2.a = 2131231075;
            s32Var2.f = file2;
            arrayList3.add(0, s32Var2);
            if (this.P != null) {
                Collections.sort(r32Var3.e, new j32(this, (byte) 0));
            }
            a0();
            hl.y(n32Var);
            this.V = true;
            int topForScroll = getTopForScroll();
            r32Var3.f();
            this.F.g1(0, topForScroll);
            return true;
        } catch (Exception e) {
            W(e.getLocalizedMessage());
            return false;
        }
    }

    public final void S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z32.S():void");
    }

    public final boolean T(android.view.View r22, java.lang.Object r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z32.T(android.view.View, java.lang.Object):boolean");
    }

    public final void U() {
        View m;
        r32 r32Var = this.x;
        r32Var.f.clear();
        ArrayList arrayList = r32Var.f;
        r32 r32Var2 = this.w;
        arrayList.addAll(r32Var2.f);
        ArrayList arrayList2 = r32Var.e;
        arrayList2.clear();
        arrayList2.addAll(r32Var2.e);
        ArrayList arrayList3 = (ArrayList) r32Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) r32Var2.h);
        r32Var.f();
        n32 n32Var = this.s;
        n32Var.setVisibility(0);
        n32 n32Var2 = this.r;
        n32Var.setPadding(n32Var2.getPaddingLeft(), n32Var2.getPaddingTop(), n32Var2.getPaddingRight(), n32Var2.getPaddingBottom());
        v22 v22Var = this.F;
        int K0 = v22Var.K0();
        if (K0 >= 0 && (m = v22Var.m(K0)) != null) {
            this.y.g1(K0, m.getTop() - n32Var.getPaddingTop());
        }
    }

    public final void V(final int i) {
        n32 n32Var;
        final float M;
        ValueAnimator ofFloat;
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.n = i;
        int i2 = 0;
        while (true) {
            int childCount = getChildCount();
            n32Var = this.r;
            if (i2 < childCount) {
                if (getChildAt(i2) == n32Var) {
                    break;
                }
                i2++;
            } else {
                i2 = 0;
                break;
            }
        }
        n32 n32Var2 = this.s;
        if (i == 1) {
            M = hl.M(150.0f);
            n32Var2.setAlpha(1.0f);
            n32Var2.setScaleX(1.0f);
            n32Var2.setScaleY(1.0f);
            n32Var2.setTranslationX(0.0f);
            removeView(n32Var2);
            addView(n32Var2, i2);
            n32Var2.setVisibility(0);
            n32Var.setTranslationX(M);
            n32Var.setAlpha(0.0f);
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.g0 = ofFloat;
        } else {
            M = hl.M(150.0f);
            n32Var.setAlpha(0.0f);
            n32Var.setScaleX(0.95f);
            n32Var.setScaleY(0.95f);
            n32Var2.setScaleX(1.0f);
            n32Var2.setScaleY(1.0f);
            n32Var2.setTranslationX(0.0f);
            n32Var2.setAlpha(1.0f);
            removeView(n32Var2);
            addView(n32Var2, i2 + 1);
            n32Var2.setVisibility(0);
            ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.g0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                z32 z32Var = z32.this;
                n32 n32Var3 = z32Var.r;
                n32 n32Var4 = z32Var.s;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                byte b = i;
                float f = M * floatValue;
                if (b == 1) {
                    n32Var3.setTranslationX(f);
                    n32Var3.setAlpha(1.0f - floatValue);
                    n32Var3.invalidate();
                    n32Var4.setAlpha(floatValue);
                    float f2 = (floatValue * 0.05f) + 0.95f;
                    n32Var4.setScaleX(f2);
                    n32Var4.setScaleY(f2);
                    return;
                }
                n32Var4.setTranslationX(f);
                n32Var4.setAlpha(Math.max(0.0f, 1.0f - floatValue));
                n32Var4.invalidate();
                n32Var3.setAlpha(floatValue);
                float f3 = (floatValue * 0.05f) + 0.95f;
                n32Var3.setScaleX(f3);
                n32Var3.setScaleY(f3);
                n32Var4.invalidate();
            }
        });
        this.g0.addListener(new lb1(this, (byte) 15));
        ValueAnimator valueAnimator2 = this.g0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.g0.setInterpolator(v43.f);
        this.g0.start();
    }

    public final void W(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getContext());
        String M0 = xd6.M0(2131689472, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = str;
        b00.u(null, 2131747550, alertDialog$Builder, null);
    }

    public final void Y() {
        xa9 adapter = this.r.getAdapter();
        int i = 0;
        boolean z = true;
        y32 y32Var = this.E;
        if (adapter != y32Var ? this.w.b() != 1 : !(y32Var.s.isEmpty() && y32Var.Q.isEmpty())) {
            z = false;
        }
        if (!z) {
            i = 8;
        }
        this.M.setVisibility(i);
        Z();
    }

    public final void Z() {
        View childAt;
        m32 m32Var = this.M;
        if (m32Var.getVisibility() != 0 || (childAt = this.r.getChildAt(0)) == null) {
            return;
        }
        float translationY = m32Var.getTranslationY();
        this.N = (childAt.getTop() + (m32Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        m32Var.setTranslationY(translationY);
    }

    public final void a0() {
        int i;
        r7 r7Var = this.G;
        if (r7Var != null && !r7Var.w()) {
            if (!this.O && !this.w.f.isEmpty()) {
                i = 8;
            } else {
                i = 0;
            }
            r7Var.setVisibility(i);
        }
    }

    @Override
    public final void d() {
        r7 r7Var = this.G;
        if (r7Var != null) {
            try {
                if (r7Var.getSearchField() != null) {
                    r7Var.getSearchField().setCursorColor(xrb.v0(xrb.j5, this.a));
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    @Override
    public int getButtonsHideOffset() {
        return hl.M(62.0f);
    }

    @Override
    public int getCurrentItemTop() {
        n32 n32Var = this.r;
        if (n32Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = n32Var.getChildAt(0);
        ba9 ba9Var = (ba9) n32Var.H(childAt);
        int y = ((((int) childAt.getY()) - hl.m) - hl.M(4.0f)) - hl.M(8.0f);
        if (y > 0 && ba9Var != null && ba9Var.b() == 0) {
            i = y;
        }
        if (y < 0 || ba9Var == null || ba9Var.b() != 0) {
            y = i;
        }
        return hl.M(13.0f) + y;
    }

    @Override
    public int getFirstOffset() {
        return hl.M(5.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.r.getPaddingTop();
    }

    @Override
    public int getSelectedItemsCount() {
        return this.U.size() + this.S.size();
    }

    @Override
    public ArrayList<xsb> getThemeDescriptions() {
        ArrayList<xsb> arrayList = new ArrayList<>();
        arrayList.add(new xsb(this.G.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.j5));
        int i = xrb.A5;
        n32 n32Var = this.r;
        arrayList.add(new xsb(n32Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(n32Var, 32, new Class[]{kga.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.b7));
        arrayList.add(new xsb(n32Var, 48, new Class[]{kga.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.a7));
        arrayList.add(new xsb(n32Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.i6));
        arrayList.add(new xsb(n32Var, 0, new Class[]{View.class}, xrb.j0, (Drawable[]) null, (wsb) null, xrb.d7));
        arrayList.add(new xsb(n32Var, 4, new Class[]{sia.class}, new String[]{"nameTextView"}, (Drawable[]) null, (wsb) null, xrb.G6));
        arrayList.add(new xsb(n32Var, 4, new Class[]{sia.class}, new String[]{"dateTextView"}, (Drawable[]) null, (wsb) null, xrb.A6));
        arrayList.add(new xsb(n32Var, 8192, new Class[]{sia.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.i7));
        arrayList.add(new xsb(n32Var, 16384, new Class[]{sia.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.k7));
        arrayList.add(new xsb(n32Var, 8, new Class[]{sia.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (wsb) null, xrb.qj));
        arrayList.add(new xsb(n32Var, 40, new Class[]{sia.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (wsb) null, xrb.rj));
        arrayList.add(new xsb(n32Var, 4, new Class[]{sia.class}, new String[]{"extTextView"}, (Drawable[]) null, (wsb) null, xrb.sj));
        return arrayList;
    }

    @Override
    public final int j() {
        return 1;
    }

    @Override
    public final boolean k() {
        r32 r32Var = this.w;
        if (r32Var.f.size() <= 0) {
            return false;
        }
        U();
        q32 q32Var = (q32) se4.m(1, r32Var.f);
        this.b.U2.setTitle(q32Var.b);
        int topForScroll = getTopForScroll();
        File file = q32Var.a;
        if (file != null) {
            R(file);
        } else {
            S();
        }
        a0();
        this.F.g1(0, topForScroll);
        V(2);
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Z();
    }

    @Override
    public final void p() {
        try {
            if (this.Q) {
                a.b.unregisterReceiver(this.f0);
                this.Q = false;
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
        this.b.U2.o(true);
        r6 t = this.b.U2.t();
        t.removeView(this.H);
        t.removeView(this.G);
    }

    public void setCanSelectOnlyImageFiles(boolean z) {
        this.a0 = z;
    }

    public void setDelegate(p32 p32Var) {
        this.R = p32Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.W = i;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
    }

    @Override
    public final void u() {
        this.H.setVisibility(8);
        this.G.setVisibility(8);
    }

    @Override
    public final void w(int i) {
        int i2;
        if (i == 6) {
            qia.I0 = !qia.I0;
            SharedPreferences.Editor edit = ef7.e1().edit();
            edit.putBoolean("sortFilesByName", qia.I0);
            edit.apply();
            this.d0 = qia.I0;
            r32 r32Var = this.w;
            Collections.sort((ArrayList) r32Var.h, new j32(this, (byte) 1));
            if (this.P != null) {
                Collections.sort(r32Var.e, new j32(this, (byte) 0));
            }
            r32Var.f();
            if (this.d0) {
                i2 = 2131232110;
            } else {
                i2 = 2131232109;
            }
            this.H.setIcon(i2);
        }
    }
}
