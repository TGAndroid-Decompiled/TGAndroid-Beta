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
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
public final class y6g implements WebMessageListenerBoundaryInterface, fe9, uda, u9, OnSuccessListener, tig, OnCompleteListener {
    public final byte a;
    public Object b;

    public y6g(int i, byte[] bArr) {
        this.a = (byte) 8;
        ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
        this.b = wrap;
        wrap.order(ByteOrder.LITTLE_ENDIAN);
    }

    public static int b(CharSequence charSequence) {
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

    public static int g(int i, String str) {
        int m = m(i);
        int b = b(str);
        return n(b) + b + m;
    }

    public static void j(CharSequence charSequence, ByteBuffer byteBuffer) {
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
                        scg.c(39, i2 - 1, "Unpaired surrogate at index ");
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

    public static int l(long j) {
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

    public static int m(int i) {
        return n(i << 3);
    }

    public static int n(int i) {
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
    public final void E(tca tcaVar, boolean z) {
        oe1 oe1Var = (oe1) tcaVar;
    }

    @Override
    public final void V(tca tcaVar, int i) {
        oe1 oe1Var = (oe1) tcaVar;
    }

    @Override
    public final void a(Bitmap bitmap) {
        ii6 ii6Var = pti.v;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            float f = width;
            int height = bitmap.getHeight();
            int e = (int) zo6.e(f, 9.0f, 16.0f, 0.5f);
            float f2 = (e - height) / 2.0f;
            RectF rectF = new RectF(0.0f, f2, f, height + f2);
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap createBitmap = Bitmap.createBitmap(width, e, config);
            new Canvas(createBitmap).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
            bitmap2 = createBitmap;
        }
        ((pti) this.b).e(0, bitmap2);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 2:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                vgg vggVar = (vgg) ((dhg) obj).k();
                Parcel c = vggVar.c();
                yfg.b(c, (fre) this.b);
                try {
                    vggVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 3:
                khg khgVar = new khg((TaskCompletionSource) obj2);
                gig gigVar = (gig) ((mhg) obj).k();
                String str = ((lhg) this.b).l;
                Parcel e = gigVar.e();
                int i = rhg.a;
                e.writeStrongBinder(khgVar);
                e.writeString(str);
                gigVar.f(e, 2);
                return;
            case 4:
                dx5 dx5Var = (dx5) this.b;
                pjg pjgVar = (pjg) obj;
                pjgVar.getClass();
                gjg gjgVar = new gjg((TaskCompletionSource) obj2, (byte) 1);
                try {
                    bqi bqiVar = (bqi) pjgVar.k();
                    Bundle B = pjgVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = pug.a;
                    obtain.writeInt(1);
                    dx5Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(gjgVar);
                    bqiVar.a.transact(14, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    jci.a(Status.h, Boolean.FALSE, gjgVar.c);
                    return;
                }
            default:
                qui quiVar = (qui) obj;
                pkg pkgVar = (pkg) quiVar.k();
                isg isgVar = ((psg) this.b).l;
                Parcel R = pkgVar.R();
                ytg.d(R, isgVar);
                pkgVar.W(R, 18);
                pkg pkgVar2 = (pkg) quiVar.k();
                pkgVar2.W(pkgVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
        }
    }

    public final void c(int i, String str) {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        i(i, 2);
        try {
            int n = n(str.length());
            if (n == n(str.length() * 3)) {
                int position = byteBuffer.position();
                if (byteBuffer.remaining() >= n) {
                    byteBuffer.position(position + n);
                    j(str, byteBuffer);
                    int position2 = byteBuffer.position();
                    byteBuffer.position(position);
                    f((position2 - position) - n);
                    byteBuffer.position(position2);
                    return;
                }
                throw new el2(position + n, byteBuffer.limit());
            }
            f(b(str));
            j(str, byteBuffer);
        } catch (BufferOverflowException e) {
            el2 el2Var = new el2(byteBuffer.position(), byteBuffer.limit());
            el2Var.initCause(e);
            throw el2Var;
        }
    }

    public final void d(int i, byte[] bArr) {
        i(i, 2);
        f(bArr.length);
        int length = bArr.length;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.remaining() >= length) {
            byteBuffer.put(bArr, 0, length);
            return;
        }
        throw new el2(byteBuffer.position(), byteBuffer.limit());
    }

    public final void e(int i) {
        byte b = (byte) i;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.hasRemaining()) {
            byteBuffer.put(b);
            return;
        }
        throw new el2(byteBuffer.position(), byteBuffer.limit());
    }

    public final void f(int i) {
        while ((i & (-128)) != 0) {
            e((i & 127) | 128);
            i >>>= 7;
        }
        e(i);
    }

    @Override
    public final void g0(tca tcaVar, int i) {
        oe1 oe1Var = (oe1) tcaVar;
    }

    @Override
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override
    public final void h(tca tcaVar, int i) {
        oe1 oe1Var = (oe1) tcaVar;
        ii6 ii6Var = nrg.i;
        ii6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        nrg nrgVar = (nrg) this.b;
        byte b = nrgVar.e;
        if (b == 0) {
            ii6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        } else if (nrgVar.h == null) {
            ii6Var.b("No need to notify with null sessionState", new Object[0]);
        } else {
            ii6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), nrgVar.h);
            Iterator it = new HashSet(nrgVar.b).iterator();
            while (it.hasNext()) {
                h0i h0iVar = (h0i) it.next();
                byte b2 = nrgVar.e;
                switch (h0iVar.a) {
                    case 0:
                        n5i.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                        n5i n5iVar = (n5i) h0iVar.b;
                        n5iVar.c();
                        ehi b3 = n5iVar.c.b(n5iVar.g);
                        sgi m = tgi.m(b3.d());
                        m.c();
                        tgi.v((tgi) m.b, b2);
                        b3.e((tgi) m.a());
                        n5iVar.a.a((ghi) b3.a(), 231);
                        n5iVar.i = false;
                        n5iVar.g = null;
                        break;
                }
            }
        }
        if (nrgVar.e == 2) {
            return;
        }
        nrgVar.c();
    }

    public final void i(int i, int i2) {
        f((i << 3) | i2);
    }

    public final void k(long j) {
        while (((-128) & j) != 0) {
            e((((int) j) & 127) | 128);
            j >>>= 7;
        }
        e((int) j);
    }

    @Override
    public final void onComplete(Task task) {
        oe1.h((oe1) ((mjg) this.b).c, "launchApplication", task);
    }

    @Override
    public final void onPostMessage(android.webkit.WebView r8, java.lang.reflect.InvocationHandler r9, android.net.Uri r10, boolean r11, java.lang.reflect.InvocationHandler r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y6g.onPostMessage(android.webkit.WebView, java.lang.reflect.InvocationHandler, android.net.Uri, boolean, java.lang.reflect.InvocationHandler):void");
    }

    @Override
    public final void onSuccess(Object obj) {
        int i;
        byte b;
        qii qiiVar;
        sei b2;
        ke1 ke1Var = (ke1) this.b;
        Bundle bundle = (Bundle) obj;
        if (rjh.j) {
            Context context = ke1Var.a;
            fd4 fd4Var = ke1Var.f;
            rjh rjhVar = new rjh(context, fd4Var, ke1Var.c, ke1Var.j, ke1Var.g);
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
            String r = of4.r(packageName, ".client_cast_analytics_data");
            if (bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") == 0) {
                b = 1;
            } else {
                b = 2;
            }
            rjhVar.h = b;
            ocf.b(context);
            rjhVar.g = ocf.a().c(y61.e).a("CAST_SENDER_SDK", new y44("proto"), hsi.f);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                rjhVar.e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
            }
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(r, 0);
            if (i != 0) {
                wqe b3 = xqe.b();
                b3.a = new nxf(fd4Var, new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"});
                b3.c = new sa4[]{lsg.c};
                b3.b = false;
                b3.d = (char) 8426;
                Task e = fd4Var.e(0, b3.a());
                ?? obj2 = new Object();
                obj2.b = rjhVar;
                obj2.c = packageName;
                obj2.a = i;
                obj2.d = sharedPreferences;
                e.addOnSuccessListener(obj2);
            }
            if (z) {
                z6i.h(sharedPreferences);
                ii6 ii6Var = qii.i;
                synchronized (qii.class) {
                    qiiVar = qii.k;
                    if (qiiVar == null) {
                        qiiVar = new qii(sharedPreferences, rjhVar, packageName);
                        qii.k = qiiVar;
                    }
                }
                String str = qiiVar.c;
                SharedPreferences sharedPreferences2 = qiiVar.b;
                HashSet hashSet = qiiVar.f;
                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                hashSet.clear();
                HashSet hashSet2 = qiiVar.g;
                hashSet2.clear();
                qiiVar.h = 0L;
                String str2 = qii.j;
                if (str2.equals(string) && str.equals(string2)) {
                    qiiVar.h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                    long currentTimeMillis = System.currentTimeMillis();
                    HashSet hashSet3 = new HashSet();
                    for (String str3 : sharedPreferences2.getAll().keySet()) {
                        if (str3.startsWith("feature_usage_timestamp_")) {
                            long j = sharedPreferences2.getLong(str3, 0L);
                            if (j != 0 && currentTimeMillis - j > 1209600000) {
                                hashSet3.add(str3);
                            } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                sei b4 = qii.b(str3.substring(41));
                                if (b4 != null) {
                                    hashSet2.add(b4);
                                    hashSet.add(b4);
                                }
                            } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (b2 = qii.b(str3.substring(41))) != null) {
                                hashSet.add(b2);
                            }
                        }
                    }
                    qiiVar.c(hashSet3);
                    qiiVar.e.post(qiiVar.d);
                } else {
                    HashSet hashSet4 = new HashSet();
                    for (String str4 : sharedPreferences2.getAll().keySet()) {
                        if (str4.startsWith("feature_usage_timestamp_")) {
                            hashSet4.add(str4);
                        }
                    }
                    hashSet4.add("feature_usage_last_report_time");
                    qiiVar.c(hashSet4);
                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str2).putString("feature_usage_package_name", str).apply();
                }
                qii.a(sei.CAST_CONTEXT);
            }
        }
    }

    @Override
    public final void r(tca tcaVar) {
        oe1 oe1Var = (oe1) tcaVar;
    }

    @Override
    public final void v(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = mug.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.Q;
        if (resultReceiver != null) {
            if (intent == null) {
                extras = null;
            } else {
                extras = intent.getExtras();
            }
            resultReceiver.send(i, extras);
        }
        int i2 = t9Var.a;
        if (i2 != -1 || i != 0) {
            mug.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final void x(tca tcaVar, int i) {
        oe1 oe1Var = (oe1) tcaVar;
    }

    @Override
    public final void y(tca tcaVar) {
        oe1 oe1Var = (oe1) tcaVar;
    }

    @Override
    public final void y0(tca tcaVar, String str) {
        oe1 oe1Var = (oe1) tcaVar;
    }

    @Override
    public final void z0(tca tcaVar, String str) {
        bx6 bx6Var;
        oe1 oe1Var = (oe1) tcaVar;
        ii6 ii6Var = nrg.i;
        nrg nrgVar = (nrg) this.b;
        ii6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(nrgVar.e));
        if (nrgVar.a.H && nrgVar.e == 2) {
            if (nrgVar.h == null) {
                ii6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                ie9 a = nrgVar.a();
                if (a == null) {
                    ii6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    ii6Var.b("resume SessionState to current session", new Object[0]);
                    zda zdaVar = nrgVar.h;
                    if (zdaVar != null && (bx6Var = zdaVar.a) != null) {
                        ie9.k.b("resume SessionState", new Object[0]);
                        z6i.e("Must be called from the main thread.");
                        if (!a.w()) {
                            ie9.t();
                        } else {
                            ie9.x(new gng(a, bx6Var, (byte) 1));
                        }
                    }
                }
            }
        }
        nrgVar.c();
    }

    public y6g(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
