package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.media.MediaExtractor;
import android.net.Uri;
import android.os.Parcel;
import android.os.PowerManager;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
import android.view.WindowInsetsAnimation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.Closeable;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class x5b implements qm0, hrb, pf2, s78, OnCompleteListener, cr9, ikf, glf {
    public final byte a;
    public Object b;
    public Object c;

    public x5b(byte b) {
        this.a = b;
        switch (b) {
            case 18:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                return;
            default:
                this.b = new Object();
                return;
        }
    }

    public static String g(x5b x5bVar) {
        List<String> list = (List) x5bVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) x5bVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (upperCase.matches("[A-F0-9]+")) {
                sb.append("/");
                sb.append(upperCase);
            } else {
                po6.j("Invalid application ID: ".concat(str));
                return null;
            }
        }
        if (list != null) {
            if (!list.isEmpty()) {
                if (str == null) {
                    sb.append("/");
                }
                sb.append("/");
                boolean z = true;
                for (String str2 : list) {
                    pg1.b(str2);
                    if (!z) {
                        sb.append(",");
                    }
                    if (!pg1.a.matcher(str2).matches()) {
                        StringBuilder sb2 = new StringBuilder(str2.length());
                        for (int i = 0; i < str2.length(); i++) {
                            char charAt = str2.charAt(i);
                            if ((charAt < 'A' || charAt > 'Z') && ((charAt < 'a' || charAt > 'z') && ((charAt < '0' || charAt > '9') && charAt != '_' && charAt != '-' && charAt != '.' && charAt != ':'))) {
                                sb2.append(String.format("%%%04x", Integer.valueOf(charAt)));
                            } else {
                                sb2.append(charAt);
                            }
                        }
                        str2 = sb2.toString();
                    }
                    sb.append(str2);
                    z = false;
                }
            } else {
                po6.j("Must specify at least one namespace");
                return null;
            }
        }
        if (str == null && list == null) {
            sb.append("/");
        }
        if (list == null) {
            sb.append("/");
        }
        sb.append("//ALLOW_IPV6");
        return sb.toString();
    }

    @Override
    public final boolean B1(ao aoVar) {
        return false;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        poe poeVar = (poe) this.c;
        w9f i = sne.i(view, w9fVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = poeVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            w9f b = sne.b(poeVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final yu8 K1() {
        return null;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final xk6 M(t67 t67Var) {
        xk6 M = ((re) this.b).M(t67Var);
        if (M == null) {
            return null;
        }
        return e4.o(M, new d05(this, (byte) 2));
    }

    @Override
    public final boolean M1(long j) {
        return ((gnd) this.c).r;
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final boolean O0(wf2 wf2Var, q9c q9cVar) {
        return false;
    }

    @Override
    public final String P0(wf2 wf2Var) {
        return null;
    }

    @Override
    public final int Q(wf2 wf2Var) {
        return 0;
    }

    @Override
    public final boolean R0(wf2 wf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final xk6 S(byte[] bArr) {
        return e4.o(((re) this.b).S(bArr), new d05(this, (byte) 2));
    }

    @Override
    public final boolean S1(vh7 vh7Var) {
        return true;
    }

    @Override
    public final by1 T() {
        return null;
    }

    @Override
    public final boolean W1(wf2 wf2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean Y1(wf2 wf2Var) {
        return false;
    }

    public final View a(int i, int i2, int i3, int i4) {
        int i5;
        p42 p42Var = (p42) this.c;
        ene eneVar = (ene) this.b;
        int j0 = eneVar.j0();
        int V0 = eneVar.V0();
        if (i2 > i) {
            i5 = 1;
        } else {
            i5 = -1;
        }
        View view = null;
        while (i != i2) {
            View O1 = eneVar.O1(i);
            int I = eneVar.I(O1);
            int X1 = eneVar.X1(O1);
            p42Var.b = j0;
            p42Var.c = V0;
            p42Var.d = I;
            p42Var.e = X1;
            if (i3 != 0) {
                p42Var.a = i3;
                if (p42Var.a()) {
                    return O1;
                }
            }
            if (i4 != 0) {
                p42Var.a = i4;
                if (p42Var.a()) {
                    view = O1;
                }
            }
            i += i5;
        }
        return view;
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        int i;
        switch (this.a) {
            case 12:
                zef zefVar = new zef((aj4) this.b, (TaskCompletionSource) obj2, (byte) 1);
                qef qefVar = (qef) ((pff) obj).k();
                Parcel c = qefVar.c();
                eef.c(c, zefVar);
                eef.b(c, (eq) this.c);
                c.writeStrongBinder(null);
                qefVar.d(c, 2);
                return;
            default:
                aj4 aj4Var = (aj4) this.b;
                yyf yyfVar = (yyf) obj;
                rag ragVar = new rag(aj4Var, (TaskCompletionSource) obj2);
                Context context = aj4Var.a;
                try {
                    i = qaf.a(context).b(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                hq9 hq9Var = (hq9) this.c;
                hq9Var.f = i;
                z4g z4gVar = (z4g) yyfVar.k();
                hq hqVar = new hq(new nu2(-1, -1, 0, true), true);
                hqVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = jsf.a;
                obtain.writeStrongBinder(ragVar);
                obtain.writeInt(1);
                hq9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                hqVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    z4gVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final CharacterStyle b0(wf2 wf2Var) {
        return null;
    }

    public final String c(String str) {
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", (String) this.c);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final boolean d0() {
        return false;
    }

    public final boolean e(View view) {
        p42 p42Var = (p42) this.c;
        ene eneVar = (ene) this.b;
        int j0 = eneVar.j0();
        int V0 = eneVar.V0();
        int I = eneVar.I(view);
        int X1 = eneVar.X1(view);
        p42Var.b = j0;
        p42Var.c = V0;
        p42Var.d = I;
        p42Var.e = X1;
        p42Var.a = 24579;
        return p42Var.a();
    }

    public final synchronized void f(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    rmf.g("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    rmf.g("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                }
                PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.c = newWakeLock;
                newWakeLock.setReferenceCounted(false);
            }
        }
        PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.c;
        if (wakeLock == null) {
            return;
        }
        if (z && z2) {
            z3 = true;
        }
        if (z3) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    @Override
    public final boolean h1(wf2 wf2Var, q9c q9cVar, boolean z) {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    @Override
    public final boolean j1(vh7 vh7Var) {
        return xr1.a(vh7Var);
    }

    @Override
    public final boolean j2(wf2 wf2Var, vh7 vh7Var) {
        return false;
    }

    @Override
    public final String k() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override
    public final boolean k0(wf2 wf2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(wf2 wf2Var, int i) {
        return false;
    }

    @Override
    public final void l(String str, long j, long j2, long j3) {
        glf glfVar = (glf) this.b;
        if (glfVar != null) {
            glfVar.l(str, j, j2, j3);
        }
    }

    @Override
    public final rpd l2() {
        return null;
    }

    @Override
    public final Closeable o(MediaExtractor mediaExtractor) {
        irb irbVar = new irb(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(irbVar);
        return irbVar;
    }

    @Override
    public final boolean o0(wf2 wf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void onComplete(Task task) {
        switch (this.a) {
            case 10:
                hbf hbfVar = (hbf) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (hbfVar.f) {
                    hbfVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((l8b) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    @Override
    public final boolean r0(wf2 wf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                return "Bounds{lower=" + ((t26) this.b) + " upper=" + ((t26) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override
    public final String u(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (!((gnd) this.c).r && TextUtils.isEmpty(trim)) {
            return null;
        }
        return trim;
    }

    @Override
    public final boolean u0(wf2 wf2Var) {
        return false;
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final void v1(wf2 wf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        g31.u(wf2Var.getContext(), str);
    }

    @Override
    public final void x(String str, long j, int i, s8f s8fVar, long j2, long j3) {
        int i2;
        zkf zkfVar = (zkf) this.c;
        if (((glf) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(zkfVar.i)};
                lr6 lr6Var = zkfVar.a;
                Log.w(lr6Var.a, lr6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((fr9) zkfVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((er9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((glf) this.b).x(str, j, i2, s8fVar, j2, j3);
        }
    }

    @Override
    public final boolean x1() {
        return false;
    }

    @Override
    public final boolean y0(long j) {
        return ((gnd) this.c).s;
    }

    @Override
    public final Object zzp() {
        boolean z;
        Map map;
        iif iifVar = (iif) this.b;
        uhf uhfVar = (uhf) this.c;
        uhfVar.getClass();
        if (iif.e()) {
            z = ((Boolean) iif.c(new fi3("gms:phenotype:phenotype_flag:debug_disable_caching", (byte) 2))).booleanValue();
        } else {
            z = false;
        }
        if (z) {
            map = uhfVar.a();
        } else {
            map = uhfVar.e;
        }
        if (map == null) {
            synchronized (uhfVar.d) {
                Map map2 = uhfVar.e;
                map = map2;
                if (map2 == null) {
                    HashMap a = uhfVar.a();
                    uhfVar.e = a;
                    map = a;
                }
            }
        }
        if (map == null) {
            map = Collections.EMPTY_MAP;
        }
        return (String) map.get(iifVar.b);
    }

    @Override
    public final void A1() {
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void B(wf2 wf2Var) {
    }

    @Override
    public final void D0(wf2 wf2Var) {
    }

    @Override
    public final void F(wf2 wf2Var) {
    }

    @Override
    public final void H1(wf2 wf2Var) {
    }

    @Override
    public final void J1(wf2 wf2Var) {
    }

    @Override
    public final void L0(wf2 wf2Var) {
    }

    @Override
    public final void P(wf2 wf2Var) {
    }

    @Override
    public final void P1(wf2 wf2Var) {
    }

    @Override
    public final void Q0(wf2 wf2Var) {
    }

    @Override
    public final void R(wf2 wf2Var) {
    }

    @Override
    public final void T0(wf2 wf2Var) {
    }

    @Override
    public final void U(vh7 vh7Var) {
    }

    @Override
    public final void W0(wf2 wf2Var) {
    }

    @Override
    public final void Z(int i) {
    }

    @Override
    public final void Z0(wf2 wf2Var) {
    }

    @Override
    public final void e0(vh7 vh7Var) {
    }

    @Override
    public final void e2(wf2 wf2Var) {
    }

    @Override
    public final void f0(String str) {
    }

    @Override
    public final void g1(wf2 wf2Var) {
    }

    @Override
    public final void i0(wf2 wf2Var) {
    }

    @Override
    public final void m1(sh7 sh7Var) {
    }

    @Override
    public final void m2(wf2 wf2Var) {
    }

    @Override
    public final void n(wf2 wf2Var) {
    }

    @Override
    public final void w1(wf2 wf2Var) {
    }

    @Override
    public final void B0(wf2 wf2Var, boolean z) {
    }

    @Override
    public final void I0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void L1(String str, String str2) {
    }

    @Override
    public final void V(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void V1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void W(wf2 wf2Var, vc8 vc8Var) {
    }

    @Override
    public final void g0(wf2 wf2Var, int i) {
    }

    @Override
    public final void l0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(wf2 wf2Var, boolean z) {
    }

    @Override
    public final void r1(wf2 wf2Var, int i) {
    }

    @Override
    public final void t0(wf2 wf2Var, long j) {
    }

    @Override
    public final void y1(wf2 wf2Var, ct0 ct0Var) {
    }

    public x5b(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    public x5b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public x5b(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public x5b(String str, List list) {
        this.a = (byte) 23;
        this.b = str;
        this.c = list;
    }

    public x5b(l8b l8bVar, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 13;
        this.b = taskCompletionSource;
        Objects.requireNonNull(l8bVar);
        this.c = l8bVar;
    }

    public x5b(s4f s4fVar) {
        this.a = (byte) 21;
        this.b = s4fVar == null ? null : s4fVar.b;
    }

    public x5b(Context context) {
        this.a = (byte) 3;
        g4h.h(context);
        Resources resources = context.getResources();
        this.b = resources;
        this.c = resources.getResourcePackageName(2131689567);
    }

    public x5b(int i) {
        this.a = (byte) 1;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public x5b(ene eneVar) {
        this.a = (byte) 5;
        this.b = eneVar;
        ?? obj = new Object();
        obj.a = 0;
        this.c = obj;
    }

    public x5b(byte b, boolean z) {
        this.a = b;
    }

    public x5b(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 9;
        this.b = f9f.f(bounds);
        this.c = f9f.e(bounds);
    }

    public x5b(poe poeVar) {
        this.a = (byte) 6;
        this.c = poeVar;
        this.b = new Rect();
    }

    @Override
    public final void E(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(wf2 wf2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(wf2 wf2Var, float f, float f2) {
    }

    @Override
    public final void c2(wf2 wf2Var, float f, float f2) {
    }

    @Override
    public final void f1(wf2 wf2Var, float f, float f2) {
    }

    @Override
    public final void h2(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(wf2 wf2Var, int i, int i2) {
    }

    @Override
    public final void s1(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w(wf2 wf2Var, float f, float f2) {
    }

    @Override
    public final void A(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void X(wf2 wf2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void p0(wf2 wf2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void q(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void H(wf2 wf2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void U0(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void b1(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void U1(wf2 wf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void u1(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
