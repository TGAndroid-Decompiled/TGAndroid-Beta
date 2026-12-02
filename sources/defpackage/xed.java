package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
public final class xed implements cf9, pfa, r9, OnSuccessListener, igd, OnCompleteListener {
    public final byte a;
    public Object b;

    public xed(int i, byte[] bArr) {
        this.a = (byte) 6;
        ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
        this.b = wrap;
        wrap.order(ByteOrder.LITTLE_ENDIAN);
    }

    public static int e(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length && charSequence.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (true) {
            if (i2 >= length) {
                break;
            }
            char charAt = charSequence.charAt(i2);
            if (charAt < 2048) {
                i3 += (127 - charAt) >>> 31;
                i2++;
            } else {
                int length2 = charSequence.length();
                while (i2 < length2) {
                    char charAt2 = charSequence.charAt(i2);
                    if (charAt2 < 2048) {
                        i += (127 - charAt2) >>> 31;
                    } else {
                        i += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i2) >= 65536) {
                                i2++;
                            } else {
                                StringBuilder sb = new StringBuilder(39);
                                sb.append("Unpaired surrogate at index ");
                                sb.append(i2);
                                throw new IllegalArgumentException(sb.toString());
                            }
                        }
                    }
                    i2++;
                }
                i3 += i;
            }
        }
        if (i3 >= length) {
            return i3;
        }
        StringBuilder sb2 = new StringBuilder(54);
        sb2.append("UTF-8 length does not fit in int: ");
        sb2.append(i3 + 4294967296L);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static int q(int i, String str) {
        int v = v(i);
        int e = e(str);
        return w(e) + e + v;
    }

    public static void s(CharSequence charSequence, ByteBuffer byteBuffer) {
        int i;
        char charAt;
        if (!byteBuffer.isReadOnly()) {
            char c = 57343;
            int i2 = 0;
            if (byteBuffer.hasArray()) {
                try {
                    byte[] array = byteBuffer.array();
                    int arrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
                    int remaining = byteBuffer.remaining();
                    int length = charSequence.length();
                    int i3 = remaining + arrayOffset;
                    while (i2 < length) {
                        int i4 = i2 + arrayOffset;
                        if (i4 >= i3 || (charAt = charSequence.charAt(i2)) >= 128) {
                            break;
                        }
                        array[i4] = (byte) charAt;
                        i2++;
                    }
                    if (i2 == length) {
                        i = arrayOffset + length;
                    } else {
                        i = arrayOffset + i2;
                        while (i2 < length) {
                            char charAt2 = charSequence.charAt(i2);
                            if (charAt2 < 128 && i < i3) {
                                array[i] = (byte) charAt2;
                                i++;
                            } else if (charAt2 < 2048 && i <= i3 - 2) {
                                int i5 = i + 1;
                                array[i] = (byte) ((charAt2 >>> 6) | 960);
                                i += 2;
                                array[i5] = (byte) ((charAt2 & '?') | 128);
                            } else if ((charAt2 < 55296 || c < charAt2) && i <= i3 - 3) {
                                array[i] = (byte) ((charAt2 >>> '\f') | 480);
                                int i6 = i + 2;
                                array[i + 1] = (byte) (((charAt2 >>> 6) & 63) | 128);
                                i += 3;
                                array[i6] = (byte) ((charAt2 & '?') | 128);
                            } else if (i <= i3 - 4) {
                                int i7 = i2 + 1;
                                if (i7 != charSequence.length()) {
                                    char charAt3 = charSequence.charAt(i7);
                                    if (Character.isSurrogatePair(charAt2, charAt3)) {
                                        int codePoint = Character.toCodePoint(charAt2, charAt3);
                                        array[i] = (byte) ((codePoint >>> 18) | 240);
                                        array[i + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                        int i8 = i + 3;
                                        array[i + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                        i += 4;
                                        array[i8] = (byte) ((codePoint & 63) | 128);
                                        i2 = i7;
                                    } else {
                                        i2 = i7;
                                    }
                                }
                                StringBuilder sb = new StringBuilder(39);
                                sb.append("Unpaired surrogate at index ");
                                sb.append(i2 - 1);
                                throw new IllegalArgumentException(sb.toString());
                            } else {
                                StringBuilder sb2 = new StringBuilder(37);
                                sb2.append("Failed writing ");
                                sb2.append(charAt2);
                                sb2.append(" at index ");
                                sb2.append(i);
                                throw new ArrayIndexOutOfBoundsException(sb2.toString());
                            }
                            i2++;
                            c = 57343;
                        }
                    }
                    byteBuffer.position(i - byteBuffer.arrayOffset());
                    return;
                } catch (ArrayIndexOutOfBoundsException e) {
                    BufferOverflowException bufferOverflowException = new BufferOverflowException();
                    bufferOverflowException.initCause(e);
                    throw bufferOverflowException;
                }
            }
            int length2 = charSequence.length();
            while (i2 < length2) {
                char charAt4 = charSequence.charAt(i2);
                char c2 = charAt4;
                if (charAt4 >= 128) {
                    if (charAt4 < 2048) {
                        byteBuffer.put((byte) ((charAt4 >>> 6) | 960));
                    } else if (charAt4 >= 55296 && 57343 >= charAt4) {
                        int i9 = i2 + 1;
                        if (i9 != charSequence.length()) {
                            char charAt5 = charSequence.charAt(i9);
                            if (Character.isSurrogatePair(charAt4, charAt5)) {
                                int codePoint2 = Character.toCodePoint(charAt4, charAt5);
                                byteBuffer.put((byte) ((codePoint2 >>> 18) | 240));
                                byteBuffer.put((byte) (((codePoint2 >>> 12) & 63) | 128));
                                byteBuffer.put((byte) (((codePoint2 >>> 6) & 63) | 128));
                                byteBuffer.put((byte) ((codePoint2 & 63) | 128));
                                i2 = i9;
                                i2++;
                            } else {
                                i2 = i9;
                            }
                        }
                        h7d.d(39, i2 - 1, "Unpaired surrogate at index ");
                        return;
                    } else {
                        byteBuffer.put((byte) ((charAt4 >>> '\f') | 480));
                        byteBuffer.put((byte) (((charAt4 >>> 6) & 63) | 128));
                    }
                    c2 = (charAt4 & '?') | 128;
                }
                byteBuffer.put((byte) c2);
                i2++;
            }
            return;
        }
        throw new ReadOnlyBufferException();
    }

    public static int u(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        if ((j & Long.MIN_VALUE) == 0) {
            return 9;
        }
        return 10;
    }

    public static int v(int i) {
        return w(i << 3);
    }

    public static int w(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        if ((i & (-268435456)) == 0) {
            return 4;
        }
        return 5;
    }

    @Override
    public final void a(iea ieaVar, int i) {
        me1 me1Var = (me1) ieaVar;
        ji6 ji6Var = jpd.i;
        ji6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        jpd jpdVar = (jpd) this.b;
        byte b = jpdVar.e;
        if (b == 0) {
            ji6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        } else if (jpdVar.h == null) {
            ji6Var.b("No need to notify with null sessionState", new Object[0]);
        } else {
            ji6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), jpdVar.h);
            Iterator it = new HashSet(jpdVar.b).iterator();
            while (it.hasNext()) {
                gye gyeVar = (gye) it.next();
                byte b2 = jpdVar.e;
                switch (gyeVar.a) {
                    case 0:
                        m3f.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                        m3f m3fVar = (m3f) gyeVar.b;
                        m3fVar.c();
                        fff b3 = m3fVar.c.b(m3fVar.g);
                        uef m = vef.m(b3.d());
                        m.c();
                        vef.v((vef) m.b, b2);
                        b3.e((vef) m.a());
                        m3fVar.a.a((hff) b3.a(), 231);
                        m3fVar.i = false;
                        m3fVar.g = null;
                        break;
                }
            }
        }
        if (jpdVar.e == 2) {
            return;
        }
        jpdVar.c();
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                zed zedVar = new zed((TaskCompletionSource) obj2);
                vfd vfdVar = (vfd) ((bfd) obj).k();
                String str = ((afd) this.b).l;
                Parcel e = vfdVar.e();
                int i = gfd.a;
                e.writeStrongBinder(zedVar);
                e.writeString(str);
                vfdVar.f(e, 2);
                return;
            case 1:
                lx5 lx5Var = (lx5) this.b;
                fhd fhdVar = (fhd) obj;
                fhdVar.getClass();
                wgd wgdVar = new wgd((TaskCompletionSource) obj2, (byte) 1);
                try {
                    eof eofVar = (eof) fhdVar.k();
                    Bundle B = fhdVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = ksd.a;
                    obtain.writeInt(1);
                    lx5Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(wgdVar);
                    eofVar.a.transact(14, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    q6f.a(Status.h, Boolean.FALSE, wgdVar.c);
                    return;
                }
            case 2:
                tsf tsfVar = (tsf) obj;
                iid iidVar = (iid) tsfVar.k();
                eqd eqdVar = ((lqd) this.b).l;
                Parcel R = iidVar.R();
                trd.d(R, eqdVar);
                iidVar.W(R, 18);
                iid iidVar2 = (iid) tsfVar.k();
                iidVar2.W(iidVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
            default:
                k3f k3fVar = new k3f((TaskCompletionSource) obj2, (byte) 1);
                yid yidVar = (yid) ((ngf) obj).k();
                Parcel R2 = yidVar.R();
                trd.d(R2, k3fVar);
                R2.writeStringArray((String[]) this.b);
                yidVar.W(R2, 6);
                return;
        }
    }

    @Override
    public final void b(iea ieaVar) {
        me1 me1Var = (me1) ieaVar;
    }

    @Override
    public final void c(iea ieaVar, int i) {
        me1 me1Var = (me1) ieaVar;
    }

    @Override
    public final void d(iea ieaVar) {
        me1 me1Var = (me1) ieaVar;
    }

    @Override
    public final void f(iea ieaVar, boolean z) {
        me1 me1Var = (me1) ieaVar;
    }

    @Override
    public final void g(Bitmap bitmap) {
        ji6 ji6Var = srf.v;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            float f = width;
            int height = bitmap.getHeight();
            int d = (int) ny6.d(f, 9.0f, 16.0f, 0.5f);
            float f2 = (d - height) / 2.0f;
            RectF rectF = new RectF(0.0f, f2, f, height + f2);
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap createBitmap = Bitmap.createBitmap(width, d, config);
            new Canvas(createBitmap).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
            bitmap2 = createBitmap;
        }
        ((srf) this.b).e(0, bitmap2);
    }

    @Override
    public final void h(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = hsd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.N;
        if (resultReceiver != null) {
            if (intent == null) {
                extras = null;
            } else {
                extras = intent.getExtras();
            }
            resultReceiver.send(i, extras);
        }
        int i2 = q9Var.a;
        if (i2 != -1 || i != 0) {
            hsd.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    public final void i(int i, String str) {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        r(i, 2);
        try {
            int w = w(str.length());
            if (w == w(str.length() * 3)) {
                int position = byteBuffer.position();
                if (byteBuffer.remaining() >= w) {
                    byteBuffer.position(position + w);
                    s(str, byteBuffer);
                    int position2 = byteBuffer.position();
                    byteBuffer.position(position);
                    p((position2 - position) - w);
                    byteBuffer.position(position2);
                    return;
                }
                throw new nm2(position + w, byteBuffer.limit());
            }
            p(e(str));
            s(str, byteBuffer);
        } catch (BufferOverflowException e) {
            nm2 nm2Var = new nm2(byteBuffer.position(), byteBuffer.limit());
            nm2Var.initCause(e);
            throw nm2Var;
        }
    }

    @Override
    public final void j(iea ieaVar, int i) {
        me1 me1Var = (me1) ieaVar;
    }

    @Override
    public final void k(iea ieaVar, int i) {
        me1 me1Var = (me1) ieaVar;
    }

    public final void l(int i, byte[] bArr) {
        r(i, 2);
        p(bArr.length);
        int length = bArr.length;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.remaining() >= length) {
            byteBuffer.put(bArr, 0, length);
            return;
        }
        throw new nm2(byteBuffer.position(), byteBuffer.limit());
    }

    @Override
    public final void m(iea ieaVar, String str) {
        me1 me1Var = (me1) ieaVar;
    }

    public final void n(int i) {
        byte b = (byte) i;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.hasRemaining()) {
            byteBuffer.put(b);
            return;
        }
        throw new nm2(byteBuffer.position(), byteBuffer.limit());
    }

    @Override
    public final void o(iea ieaVar, String str) {
        hx6 hx6Var;
        me1 me1Var = (me1) ieaVar;
        ji6 ji6Var = jpd.i;
        jpd jpdVar = (jpd) this.b;
        ji6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(jpdVar.e));
        if (jpdVar.a.E && jpdVar.e == 2) {
            if (jpdVar.h == null) {
                ji6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                ff9 a = jpdVar.a();
                if (a == null) {
                    ji6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    ji6Var.b("resume SessionState to current session", new Object[0]);
                    ufa ufaVar = jpdVar.h;
                    if (ufaVar != null && (hx6Var = ufaVar.a) != null) {
                        ff9.k.b("resume SessionState", new Object[0]);
                        v2f.e("Must be called from the main thread.");
                        if (!a.w()) {
                            ff9.t();
                        } else {
                            ff9.x(new ald(a, hx6Var, (byte) 1));
                        }
                    }
                }
            }
        }
        jpdVar.c();
    }

    @Override
    public final void onComplete(Task task) {
        me1.h((me1) ((chd) this.b).c, "launchApplication", task);
    }

    @Override
    public final void onSuccess(Object obj) {
        int i;
        byte b;
        rgf rgfVar;
        tcf b2;
        ie1 ie1Var = (ie1) this.b;
        Bundle bundle = (Bundle) obj;
        if (phe.j) {
            Context context = ie1Var.a;
            jd4 jd4Var = ie1Var.f;
            phe pheVar = new phe(context, jd4Var, ie1Var.c, ie1Var.j, ie1Var.g);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE")) {
                i = bundle.getInt("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", 0);
            } else if (bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED") && bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", false)) {
                i = 1;
            } else {
                i = 0;
            }
            boolean z = bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED", false);
            if (i == 0) {
                if (z) {
                    i = 0;
                    z = true;
                } else {
                    return;
                }
            }
            String packageName = context.getPackageName();
            Locale locale = Locale.ROOT;
            String o = jg4.o(packageName, ".client_cast_analytics_data");
            if (bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") == 0) {
                b = 1;
            } else {
                b = 2;
            }
            pheVar.h = b;
            gbc.b(context);
            pheVar.g = gbc.a().c(o61.e).a("CAST_SENDER_SDK", new q54("proto"), xgf.f);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                pheVar.e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
            }
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(o, 0);
            if (i != 0) {
                tpb b3 = upb.b();
                b3.a = new xed(jd4Var, new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"});
                b3.c = new bb4[]{wpd.c};
                b3.b = false;
                b3.d = (char) 8426;
                jd4Var.e(0, b3.a()).addOnSuccessListener(new qrf(pheVar, packageName, i, sharedPreferences));
            }
            if (z) {
                v2f.h(sharedPreferences);
                ji6 ji6Var = rgf.i;
                synchronized (rgf.class) {
                    rgfVar = rgf.k;
                    if (rgfVar == null) {
                        rgfVar = new rgf(sharedPreferences, pheVar, packageName);
                        rgf.k = rgfVar;
                    }
                }
                String str = rgfVar.c;
                SharedPreferences sharedPreferences2 = rgfVar.b;
                HashSet hashSet = rgfVar.f;
                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                hashSet.clear();
                HashSet hashSet2 = rgfVar.g;
                hashSet2.clear();
                rgfVar.h = 0L;
                String str2 = rgf.j;
                if (str2.equals(string) && str.equals(string2)) {
                    rgfVar.h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                    long currentTimeMillis = System.currentTimeMillis();
                    HashSet hashSet3 = new HashSet();
                    for (String str3 : sharedPreferences2.getAll().keySet()) {
                        if (str3.startsWith("feature_usage_timestamp_")) {
                            long j = sharedPreferences2.getLong(str3, 0L);
                            if (j != 0 && currentTimeMillis - j > 1209600000) {
                                hashSet3.add(str3);
                            } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                tcf b4 = rgf.b(str3.substring(41));
                                if (b4 != null) {
                                    hashSet2.add(b4);
                                    hashSet.add(b4);
                                }
                            } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (b2 = rgf.b(str3.substring(41))) != null) {
                                hashSet.add(b2);
                            }
                        }
                    }
                    rgfVar.c(hashSet3);
                    rgfVar.e.post(rgfVar.d);
                } else {
                    HashSet hashSet4 = new HashSet();
                    for (String str4 : sharedPreferences2.getAll().keySet()) {
                        if (str4.startsWith("feature_usage_timestamp_")) {
                            hashSet4.add(str4);
                        }
                    }
                    hashSet4.add("feature_usage_last_report_time");
                    rgfVar.c(hashSet4);
                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str2).putString("feature_usage_package_name", str).apply();
                }
                rgf.a(tcf.CAST_CONTEXT);
            }
        }
    }

    public final void p(int i) {
        while ((i & (-128)) != 0) {
            n((i & 127) | 128);
            i >>>= 7;
        }
        n(i);
    }

    public final void r(int i, int i2) {
        p((i << 3) | i2);
    }

    public final void t(long j) {
        while (((-128) & j) != 0) {
            n((((int) j) & 127) | 128);
            j >>>= 7;
        }
        n((int) j);
    }

    public xed(jd4 jd4Var, String[] strArr) {
        this.a = (byte) 5;
        this.b = strArr;
    }

    public xed(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
