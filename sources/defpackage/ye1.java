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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tlgen.TLMethod_channels_setDiscussionGroup;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ChatsWidgetConfigActivity;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;
public final class ye1 implements we, kf1, af3, axc, dc6, gk9, hs7, at0, q26, kn9, CameraController.VideoTakeCallback, wn8, v42, nqb, jvb, ResultCallback, i14 {
    public final byte a;
    public final Object b;

    public ye1(lt1 lt1Var, boolean z) {
        this.a = (byte) 10;
        this.b = lt1Var;
    }

    @Override
    public final void Z(long j, int i, tl8 tl8Var) {
        tl8Var.run();
    }

    @Override
    public final void a(bf3 bf3Var) {
        eh1 eh1Var = (eh1) bf3Var;
        eh1Var.clear();
        ((fh1) this.b).b.add(eh1Var);
    }

    @Override
    public final boolean b(mo4 mo4Var, int i, Bundle bundle) {
        x12 x12Var = (x12) this.b;
        ChatActivityEnterView chatActivityEnterView = x12Var.j2;
        if (chatActivityEnterView.o9) {
            return true;
        }
        int i2 = b41.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((s26) mo4Var.b).c();
            } catch (Exception unused) {
                return false;
            }
        }
        s26 s26Var = (s26) mo4Var.b;
        if (!s26Var.getDescription().hasMimeType("image/gif") && !epa.w0(s26Var.b(), null)) {
            x12Var.K(s26Var.b(), s26Var.getDescription().getMimeType(0));
            return true;
        } else if (chatActivityEnterView.d()) {
            el.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new e31(x12Var, mo4Var, (byte) 23), chatActivityEnterView.N4);
            return true;
        } else {
            x12Var.M(mo4Var, true, 0, 0);
            return true;
        }
    }

    @Override
    public final void c(ArrayList arrayList) {
        ms1 ms1Var = (ms1) this.b;
        wx1 wx1Var = ms1Var.p;
        if (wx1Var.getParentActivity() != null && wx1Var.getParentActivity() != null) {
            ls1 ls1Var = new ls1(ms1Var, wx1Var, wx1Var.getParentActivity(), wx1Var.Ma, arrayList);
            boolean d8 = wx1Var.d8();
            ls1Var.j0 = d8;
            ls1Var.h = d8;
            ls1Var.q0 = false;
            wx1Var.S5(false);
            wx1Var.showDialog(ls1Var);
        }
    }

    @Override
    public final boolean d(int i, View view) {
        Object O;
        e72 e72Var = (e72) this.b;
        zn9 adapter = e72Var.N.getAdapter();
        w62 w62Var = e72Var.P;
        if (adapter == w62Var) {
            O = w62Var.E(i);
        } else {
            d72 d72Var = e72Var.S;
            O = d72Var.O(d72Var.S(i), d72Var.Q(i));
        }
        return e72Var.h0(view, O);
    }

    @Override
    public final void e() {
        ChatsWidgetConfigActivity chatsWidgetConfigActivity = (ChatsWidgetConfigActivity) this.b;
        int i = ChatsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", chatsWidgetConfigActivity.I);
        chatsWidgetConfigActivity.setResult(-1, intent);
        chatsWidgetConfigActivity.finish();
    }

    public final ug1 f(ma7 ma7Var) {
        InputStream inputStream;
        vg1 vg1Var = (vg1) this.b;
        URL url = (URL) ma7Var.b;
        String c = wff.c("CctTransportBackend");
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
        String str = (String) ma7Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                ci3 ci3Var = vg1Var.a;
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                t96 t96Var = (t96) ci3Var.a;
                z96 z96Var = new z96(bufferedWriter, t96Var.a, t96Var.b, t96Var.c, t96Var.d);
                z96Var.h((sa0) ma7Var.c);
                z96Var.j();
                z96Var.b.flush();
                gZIPOutputStream.close();
                if (outputStream != null) {
                    outputStream.close();
                }
                int responseCode = httpURLConnection.getResponseCode();
                Integer valueOf = Integer.valueOf(responseCode);
                String c2 = wff.c("CctTransportBackend");
                if (Log.isLoggable(c2, 4)) {
                    Log.i(c2, String.format("Status Code: %d", valueOf));
                }
                wff.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                wff.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                    if (responseCode != 200) {
                        return new ug1(responseCode, null, 0L);
                    }
                    InputStream inputStream2 = httpURLConnection.getInputStream();
                    try {
                        if ("gzip".equals(httpURLConnection.getHeaderField("Content-Encoding"))) {
                            inputStream = new GZIPInputStream(inputStream2);
                        } else {
                            inputStream = inputStream2;
                        }
                        ug1 ug1Var = new ug1(responseCode, null, yc0.a(new BufferedReader(new InputStreamReader(inputStream))).a);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        return ug1Var;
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
                return new ug1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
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
            wff.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new ug1(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            wff.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new ug1(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            wff.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new ug1(400, null, 0L);
        } catch (qa4 e4) {
            e = e4;
            wff.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new ug1(400, null, 0L);
        }
    }

    public final void g(String str) {
        wx1 wx1Var = ((ew1) this.b).U;
        if (str.startsWith("@")) {
            wx1Var.getMessagesController().N3(str.substring(1), wx1Var, 0, null);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/")) {
                wx1Var.e0.R1(null, str, false, false);
                if (wx1Var.e0.getFieldText() == null) {
                    wx1Var.J7(false);
                    return;
                }
                return;
            }
            wx1Var.Wa(0, str, null, null, false);
        } else {
            eq3 eq3Var = new eq3(null);
            eq3Var.s2 = str;
            wx1Var.presentFragment(eq3Var);
        }
    }

    @Override
    public final float get() {
        return ((q42) this.b).getBottom();
    }

    @Override
    public final void j(Exception exc) {
        ((ct0) this.b).setClickable(false);
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        hm1 hm1Var = (hm1) this.b;
        yrc yrcVar = (yrc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        jm1 jm1Var = hm1Var.f;
        Object obj3 = yrcVar.H;
        if (obj3 instanceof TL_stars.StarsTransaction) {
            eib.t1(hm1Var.getContext(), true, jm1Var.f, hm1Var.c, (TL_stars.StarsTransaction) yrcVar.H, hm1Var.b);
        } else if (obj3 instanceof TL_stats.BroadcastRevenueTransaction) {
            nm1.N(hm1Var.getContext(), hm1Var.c, (TL_stats.BroadcastRevenueTransaction) yrcVar.H, jm1Var.f, hm1Var.b);
        }
    }

    @Override
    public final void onComplete(Object obj) {
        mj2 mj2Var = (mj2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            mj2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        l17 l17Var;
        t82 t82Var = (t82) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t82Var.e;
        y42 y42Var = chatAttachAlertPhotoLayout.d;
        if (t82Var.a != null && !y42Var.Z0 && chatAttachAlertPhotoLayout.h0 != null) {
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
                    l17Var = new l17(i4, t82Var.a.getAbsolutePath(), 0, true, i3, i2);
                    l17Var.E = (int) (((float) j) / 1000.0f);
                    l17Var.c = str;
                    if (y42Var.c2 != 0) {
                        d17 d17Var = new d17();
                        l17Var.A = d17Var;
                        d17Var.l = true;
                        d17Var.u = false;
                        d17Var.v = 1.0f;
                    }
                    chatAttachAlertPhotoLayout.I0(l17Var, false, false);
                }
            } catch (Exception unused2) {
                i = 0;
            }
            int i32 = i;
            int i42 = ChatAttachAlertPhotoLayout.X1;
            ChatAttachAlertPhotoLayout.X1 = i42 - 1;
            l17Var = new l17(i42, t82Var.a.getAbsolutePath(), 0, true, i32, i2);
            l17Var.E = (int) (((float) j) / 1000.0f);
            l17Var.c = str;
            if (y42Var.c2 != 0 && chatAttachAlertPhotoLayout.h0.isFrontface()) {
                d17 d17Var2 = new d17();
                l17Var.A = d17Var2;
                d17Var2.l = true;
                d17Var2.u = false;
                d17Var2.v = 1.0f;
            }
            chatAttachAlertPhotoLayout.I0(l17Var, false, false);
        }
    }

    @Override
    public final void p(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                wx1 wx1Var = ((lt1) obj).b.b;
                wx1Var.Pa(wx1Var.w4, true);
                return;
            case 11:
                wx1 wx1Var2 = ((sv1) obj).l1;
                if (z) {
                    wx1Var2.o6();
                    UndoView undoView = wx1Var2.R3;
                    if (undoView != null) {
                        undoView.j(76, 0L, null);
                        return;
                    }
                    return;
                }
                return;
            default:
                ok2 ok2Var = ((gk2) obj).l1;
                if (z && ok2.j0(ok2Var) != null) {
                    e eVar = (e) ok2.l0(ok2Var).getFragmentStack().get(ok2.k0(ok2Var).getFragmentStack().size() - 2);
                    if (eVar instanceof id2) {
                        eVar.removeSelfFromStack();
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", ok2Var.Q);
                        id2 id2Var = new id2(bundle);
                        id2Var.y0(ok2Var.r);
                        ((ActionBarLayout) ok2.n0(ok2Var)).b(ok2.m0(ok2Var).getFragmentStack().size() - 1, id2Var);
                        ok2Var.finishFragment();
                        id2Var.c.j(76, 0L, null);
                        return;
                    }
                    ok2Var.finishFragment();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean r(long j, int i, int i2, int i3, kvb kvbVar) {
        yb2 yb2Var = (yb2) ((xb2) this.b).T;
        ImageReceiver imageReceiver = yb2Var.a;
        kvbVar.c = imageReceiver;
        kvbVar.l = imageReceiver;
        xb2 xb2Var = yb2Var.K;
        kvbVar.m = xb2Var;
        boolean z = xb2Var.w;
        yb2 yb2Var2 = yb2Var.O.e;
        kvbVar.a = yb2Var2;
        kvbVar.k = yb2Var2.getAlpha();
        kvbVar.h = 0.0f;
        kvbVar.i = cn.q.y;
        kvbVar.g = (View) yb2Var.getParent();
        return true;
    }

    @Override
    public final void y(ef efVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                uub uubVar = ((kub) ((bf1) obj)).V1;
                jub jubVar = uubVar.b1;
                if (jubVar != null) {
                    jubVar.s(null, null, true);
                }
                ytb ytbVar = uubVar.z1;
                if (ytbVar != null) {
                    ytbVar.h0();
                }
                kub kubVar = uubVar.g1;
                if (kubVar != null) {
                    kubVar.setHasRoundVideo(false);
                }
                crb crbVar = uubVar.O1;
                if (crbVar != null) {
                    File file = crbVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        crbVar = uubVar.O1;
                        crbVar.o0 = null;
                    }
                    if (crbVar.p0 != null) {
                        try {
                            new File(uubVar.O1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        uubVar.O1.p0 = null;
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ((jl1) obj).n0(efVar);
                return;
            case 7:
                ((vo1) obj).run();
                return;
            case 9:
                wx1 wx1Var = ((mt1) obj).b;
                wx1Var.finishFragment();
                wx1Var.getNotificationCenter().k(130, wx1Var.i4);
                return;
            case 13:
                wx1 wx1Var2 = ((yv1) obj).a.U;
                i2 = ((e) wx1Var2).currentAccount;
                mj2.e(i2).a(wx1Var2.p6, true, true);
                return;
            case 14:
                ((s12) obj).a.Y0.p();
                return;
            case 16:
                ((a12) obj).run();
                cq7.g1().edit().putBoolean("trimvoicehint", false).apply();
                return;
            case 20:
                ((aa2) obj).a.T.p();
                return;
            case 24:
                ((od2) obj).b.m0();
                return;
            case 25:
                se2 se2Var = (se2) obj;
                boolean z = se2Var.s;
                if (!z || se2Var.h.linked_chat_id != 0) {
                    ef[] efVarArr = {new ef(3, null, se2Var.getParentActivity())};
                    TLMethod_channels_setDiscussionGroup tLMethod_channels_setDiscussionGroup = new TLMethod_channels_setDiscussionGroup();
                    if (z) {
                        tLMethod_channels_setDiscussionGroup.broadcast = cq7.k1(se2Var.f);
                        tLMethod_channels_setDiscussionGroup.group = new TLRPC.TL_inputChannelEmpty();
                    } else {
                        tLMethod_channels_setDiscussionGroup.broadcast = new TLRPC.TL_inputChannelEmpty();
                        tLMethod_channels_setDiscussionGroup.group = cq7.k1(se2Var.f);
                    }
                    cn.h3(new ge2(se2Var, efVarArr, se2Var.getConnectionsManager().sendRequest(tLMethod_channels_setDiscussionGroup, new ln(se2Var, efVarArr, (byte) 21)), (byte) 0), 500L);
                    return;
                }
                return;
            default:
                ((hg) obj).a(1);
                return;
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public ye1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final long mo26get() {
        return ((sb2) this.b).g;
    }

    @Override
    public final void h(boolean z) {
    }

    @Override
    public final void onError(Throwable th) {
    }
}
