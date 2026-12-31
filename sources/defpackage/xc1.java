package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ChatsWidgetConfigActivity;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;
public final class xc1 implements te, jd1, ja3, wjf, r26, h89, ni7, qr0, ot5, hb9, CameraController.VideoTakeCallback, gd8, p12, lab, afb, ResultCallback, ow3 {
    public final byte a;
    public final Object b;

    public xc1(t41 t41Var, boolean z) {
        this.a = (byte) 10;
        this.b = t41Var;
    }

    @Override
    public final void a(ka3 ka3Var) {
        df1 df1Var = (df1) ka3Var;
        df1Var.clear();
        ((ef1) this.b).b.add(df1Var);
    }

    @Override
    public final boolean b(lh3 lh3Var, int i, Bundle bundle) {
        ux1 ux1Var = (ux1) this.b;
        ChatActivityEnterView chatActivityEnterView = ux1Var.j2;
        if (chatActivityEnterView.o9) {
            return true;
        }
        int i2 = k21.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((qt5) lh3Var.b).b();
            } catch (Exception unused) {
                return false;
            }
        }
        qt5 qt5Var = (qt5) lh3Var.b;
        if (!qt5Var.getDescription().hasMimeType("image/gif") && !hba.w0(qt5Var.a(), null)) {
            ux1Var.K(qt5Var.a(), qt5Var.getDescription().getMimeType(0));
            return true;
        } else if (chatActivityEnterView.e()) {
            sk.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new o11(ux1Var, lh3Var, (byte) 23), chatActivityEnterView.N4);
            return true;
        } else {
            ux1Var.P(lh3Var, true, 0, 0);
            return true;
        }
    }

    @Override
    public final void d(ArrayList arrayList) {
        gq1 gq1Var = (gq1) this.b;
        wu1 wu1Var = gq1Var.p;
        if (wu1Var.getParentActivity() != null && wu1Var.getParentActivity() != null) {
            fq1 fq1Var = new fq1(gq1Var, wu1Var, wu1Var.getParentActivity(), wu1Var.Na, arrayList, (byte) 0);
            boolean g8 = wu1Var.g8();
            fq1Var.j0 = g8;
            fq1Var.h = g8;
            fq1Var.q0 = false;
            wu1Var.T5(false);
            wu1Var.showDialog(fq1Var);
        }
    }

    public final te1 e(f17 f17Var) {
        InputStream inputStream;
        ue1 ue1Var = (ue1) this.b;
        URL url = (URL) f17Var.b;
        String c = b3i.c("CctTransportBackend");
        if (Log.isLoggable(c, 4)) {
            Log.i(c, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(130000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.3.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) f17Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                bn3 bn3Var = ue1Var.a;
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                h06 h06Var = (h06) bn3Var.b;
                n06 n06Var = new n06(bufferedWriter, h06Var.a, h06Var.b, h06Var.c, h06Var.d);
                n06Var.h((v90) f17Var.c);
                n06Var.j();
                n06Var.b.flush();
                gZIPOutputStream.close();
                if (outputStream != null) {
                    outputStream.close();
                }
                int responseCode = httpURLConnection.getResponseCode();
                Integer valueOf = Integer.valueOf(responseCode);
                String c2 = b3i.c("CctTransportBackend");
                if (Log.isLoggable(c2, 4)) {
                    Log.i(c2, String.format("Status Code: %d", valueOf));
                }
                b3i.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                b3i.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                    if (responseCode != 200) {
                        return new te1(responseCode, null, 0L);
                    }
                    InputStream inputStream2 = httpURLConnection.getInputStream();
                    try {
                        if ("gzip".equals(httpURLConnection.getHeaderField("Content-Encoding"))) {
                            inputStream = new GZIPInputStream(inputStream2);
                        } else {
                            inputStream = inputStream2;
                        }
                        te1 te1Var = new te1(responseCode, null, bc0.a(new BufferedReader(new InputStreamReader(inputStream))).a);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        return te1Var;
                    } catch (Throwable th) {
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
                return new te1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
            } catch (Throwable th3) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (ConnectException e) {
            e = e;
            b3i.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new te1(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            b3i.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new te1(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            b3i.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new te1(400, null, 0L);
        } catch (z44 e4) {
            e = e4;
            b3i.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new te1(400, null, 0L);
        }
    }

    @Override
    public final boolean f(int i, View view) {
        Object O;
        y32 y32Var = (y32) this.b;
        vb9 adapter = y32Var.N.getAdapter();
        q32 q32Var = y32Var.P;
        if (adapter == q32Var) {
            O = q32Var.E(i);
        } else {
            x32 x32Var = y32Var.S;
            O = x32Var.O(x32Var.S(i), x32Var.Q(i));
        }
        return y32Var.h0(view, O);
    }

    @Override
    public final boolean g(long j, int i, int i2, int i3, bfb bfbVar) {
        l82 l82Var = (l82) ((k82) this.b).T;
        ImageReceiver imageReceiver = l82Var.a;
        bfbVar.c = imageReceiver;
        bfbVar.l = imageReceiver;
        k82 k82Var = l82Var.K;
        bfbVar.m = k82Var;
        boolean z = k82Var.w;
        l82 l82Var2 = l82Var.O.e;
        bfbVar.a = l82Var2;
        bfbVar.k = l82Var2.getAlpha();
        bfbVar.h = 0.0f;
        bfbVar.i = pm.q.y;
        bfbVar.g = (View) l82Var.getParent();
        return true;
    }

    @Override
    public final float get() {
        return ((k12) this.b).getBottom();
    }

    public final void h(String str) {
        wu1 wu1Var = ((nt1) this.b).U;
        if (str.startsWith("@")) {
            wu1Var.getMessagesController().M3(str.substring(1), wu1Var, 0, null);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/")) {
                wu1Var.e0.S1(null, str, false, false);
                if (wu1Var.e0.getFieldText() == null) {
                    wu1Var.M7(false);
                    return;
                }
                return;
            }
            wu1Var.Za(0, str, null, null, false);
        } else {
            jl3 jl3Var = new jl3(null);
            jl3Var.s2 = str;
            wu1Var.presentFragment(jl3Var);
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        bk1 bk1Var = (bk1) this.b;
        aff affVar = (aff) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (affVar.H instanceof kyc) {
            n2b.t1(bk1Var.getContext(), true, bk1Var.f.f, bk1Var.c, (kyc) affVar.H, bk1Var.b);
        }
    }

    @Override
    public final void k() {
        ChatsWidgetConfigActivity chatsWidgetConfigActivity = (ChatsWidgetConfigActivity) this.b;
        int i = ChatsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", chatsWidgetConfigActivity.I);
        chatsWidgetConfigActivity.setResult(-1, intent);
        chatsWidgetConfigActivity.finish();
    }

    @Override
    public final void m(Exception exc) {
        ((sr0) this.b).setClickable(false);
    }

    @Override
    public final void onComplete(Object obj) {
        gf2 gf2Var = (gf2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            gf2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        ds6 ds6Var;
        l52 l52Var = (l52) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = l52Var.e;
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        if (l52Var.a != null && !s12Var.Z0 && chatAttachAlertPhotoLayout.h0 != null) {
            ChatAttachAlertPhotoLayout.T1 = false;
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(new File(str).getAbsolutePath(), options);
                i = options.outWidth;
                try {
                    i2 = options.outHeight;
                } catch (Exception unused) {
                    i2 = 0;
                    int i3 = i;
                    int i4 = ChatAttachAlertPhotoLayout.X1;
                    ChatAttachAlertPhotoLayout.X1 = i4 - 1;
                    ds6Var = new ds6(i4, l52Var.a.getAbsolutePath(), 0, true, i3, i2);
                    ds6Var.E = (int) (((float) j) / 1000.0f);
                    ds6Var.c = str;
                    if (s12Var.c2 != 0) {
                        wr6 wr6Var = new wr6();
                        ds6Var.A = wr6Var;
                        wr6Var.l = true;
                        wr6Var.u = false;
                        wr6Var.v = 1.0f;
                    }
                    chatAttachAlertPhotoLayout.I0(ds6Var, false, false);
                }
            } catch (Exception unused2) {
                i = 0;
            }
            int i32 = i;
            int i42 = ChatAttachAlertPhotoLayout.X1;
            ChatAttachAlertPhotoLayout.X1 = i42 - 1;
            ds6Var = new ds6(i42, l52Var.a.getAbsolutePath(), 0, true, i32, i2);
            ds6Var.E = (int) (((float) j) / 1000.0f);
            ds6Var.c = str;
            if (s12Var.c2 != 0 && chatAttachAlertPhotoLayout.h0.isFrontface()) {
                wr6 wr6Var2 = new wr6();
                ds6Var.A = wr6Var2;
                wr6Var2.l = true;
                wr6Var2.u = false;
                wr6Var2.v = 1.0f;
            }
            chatAttachAlertPhotoLayout.I0(ds6Var, false, false);
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                neb nebVar = ((eeb) ((ad1) obj)).V1;
                deb debVar = nebVar.b1;
                if (debVar != null) {
                    debVar.s(null, null, true);
                }
                sdb sdbVar = nebVar.z1;
                if (sdbVar != null) {
                    sdbVar.h0();
                }
                eeb eebVar = nebVar.g1;
                if (eebVar != null) {
                    eebVar.setHasRoundVideo(false);
                }
                bbb bbbVar = nebVar.O1;
                if (bbbVar != null) {
                    File file = bbbVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        bbbVar = nebVar.O1;
                        bbbVar.o0 = null;
                    }
                    if (bbbVar.p0 != null) {
                        try {
                            new File(nebVar.O1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        nebVar.O1.p0 = null;
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ((ej1) obj).n0(bfVar);
                return;
            case 7:
                ((om1) obj).run();
                return;
            case 9:
                wu1 wu1Var = ((dr1) obj).b;
                wu1Var.finishFragment();
                wu1Var.getNotificationCenter().k(130, wu1Var.i4);
                return;
            case 13:
                wu1 wu1Var2 = ((ht1) obj).a.U;
                i2 = ((e) wu1Var2).currentAccount;
                gf2.e(i2).a(wu1Var2.q6, true, true);
                return;
            case 14:
                ((ry1) obj).a.Y0.p();
                return;
            case 16:
                ((ay1) obj).run();
                gg7.g1().edit().putBoolean("trimvoicehint", false).apply();
                return;
            case 20:
                ((r62) obj).a.T.p();
                return;
            case 24:
                ((ga2) ((aa2) obj).c).m0();
                return;
            case 25:
                wa2 wa2Var = (wa2) obj;
                boolean z = wa2Var.s;
                if (!z || wa2Var.h.linked_chat_id != 0) {
                    bf[] bfVarArr = {new bf(3, null, wa2Var.getParentActivity())};
                    ?? tLMethod = new TLMethod();
                    if (z) {
                        tLMethod.broadcast = gg7.k1(wa2Var.f);
                        tLMethod.group = new TLObject();
                    } else {
                        tLMethod.broadcast = new TLObject();
                        tLMethod.group = gg7.k1(wa2Var.f);
                    }
                    pm.i3(new oa2(wa2Var, bfVarArr, wa2Var.getConnectionsManager().sendRequest(tLMethod, new ym(wa2Var, bfVarArr, (byte) 21)), (byte) 0), 500L);
                    return;
                }
                return;
            default:
                ((wf) obj).a(1);
                return;
        }
    }

    @Override
    public final void s(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                wu1 wu1Var = ((dr1) ((t41) obj).c).b;
                wu1Var.Sa(wu1Var.w4, true);
                return;
            case 11:
                wu1 wu1Var2 = (wu1) ((ct1) obj).l1;
                if (z) {
                    wu1Var2.o6();
                    UndoView undoView = wu1Var2.R3;
                    if (undoView != null) {
                        undoView.j(76, 0L, null);
                        return;
                    }
                    return;
                }
                return;
            default:
                ig2 ig2Var = (ig2) ((ct1) obj).l1;
                if (z && ig2.j0(ig2Var) != null) {
                    e eVar = (e) ig2.l0(ig2Var).getFragmentStack().get(ig2.k0(ig2Var).getFragmentStack().size() - 2);
                    if (eVar instanceof u92) {
                        eVar.removeSelfFromStack();
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", ig2Var.Q);
                        u92 u92Var = new u92(bundle);
                        u92Var.x0(ig2Var.r);
                        ((ActionBarLayout) ig2.n0(ig2Var)).b(ig2.m0(ig2Var).getFragmentStack().size() - 1, u92Var);
                        ig2Var.finishFragment();
                        u92Var.c.j(76, 0L, null);
                        return;
                    }
                    ig2Var.finishFragment();
                    return;
                }
                return;
        }
    }

    @Override
    public final void z(long j, int i, hb8 hb8Var) {
        hb8Var.run();
    }

    @Override
    public final void onError(Throwable th) {
    }

    public xc1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final long mo25get() {
        return ((f82) this.b).g;
    }

    @Override
    public final void c(boolean z) {
    }

    @Override
    public final void onError(jxb jxbVar) {
    }
}
