package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_messages_getFactCheck;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class xpc implements kyc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xpc(PhotoViewer photoViewer, String str, a27 a27Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = a27Var;
        this.b = j;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = null;
        yx9 yx9Var = null;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                hqc hqcVar = (hqc) obj4;
                fi7 fi7Var = (fi7) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = fi7Var.k;
                if (tL_textWithEntities != null) {
                    str = str2;
                }
                message.translatedSummaryLanguage = str;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                hqcVar.getMessagesStorage().c2(j, fi7Var.k);
                j38.f(hqcVar.currentAccount).k(131, fi7Var, Boolean.TRUE);
                return;
            case 1:
                ((jd2) obj4).n0((ef) obj3, (TL_stories.TL_premium_boostsStatus) obj2, this.b, (ak1) obj);
                return;
            case 2:
                en3 en3Var = (en3) obj4;
                dn3 dn3Var = (dn3) obj2;
                ((ef) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    svb D = svb.D(en3Var.i0.getParentActivity(), en3Var.f);
                    D.R = j;
                    jvb jvbVar = D.g1;
                    if (jvbVar != null) {
                        jvbVar.setDialogId(j);
                    }
                    D.Q = false;
                    D.R(ovb.c(dn3Var));
                    return;
                }
                return;
            case 3:
                e[] eVarArr = (e[]) obj2;
                Runnable runnable = (Runnable) obj;
                ((ef) obj3).dismiss();
                gq3 gq3Var = ((dp3) obj4).b;
                gq3Var.getMessagesController().f3(Long.valueOf(j), null, 32);
                aq3 aq3Var = gq3Var.H2;
                gq3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (aq3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(dt7.a(-j, 0L));
                    aq3Var.t(gq3Var, arrayList, null, false, gq3Var.O2, gq3Var.P2, gq3Var.Q2, null);
                    return;
                }
                return;
            case 4:
                fg4 fg4Var = (fg4) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                TLMethod_messages_getFactCheck tLMethod_messages_getFactCheck = new TLMethod_messages_getFactCheck();
                int i = fg4Var.a;
                tLMethod_messages_getFactCheck.peer = pq7.v1(i).m1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    eg4 eg4Var = (eg4) arrayList2.get(i3);
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) arrayList3.get(i3);
                    if (tL_factCheck == null) {
                        arrayList4.add(eg4Var);
                        tLMethod_messages_getFactCheck.msg_id.add(Integer.valueOf(eg4Var.a));
                    } else {
                        fg4Var.d.remove(eg4Var);
                        kyc kycVar = (kyc) hashMap.get(eg4Var);
                        if (kycVar != null) {
                            kycVar.a(tL_factCheck);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    j38.f(i).k(231, new Object[0]);
                }
                if (!tLMethod_messages_getFactCheck.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getFactCheck, new ww0(fg4Var, tLMethod_messages_getFactCheck, arrayList4, hashMap, (byte) 5));
                    return;
                }
                return;
            case 5:
                q85 q85Var = (q85) obj3;
                l31 l31Var = (l31) obj;
                l31Var.d();
                q85Var.j1(j, new gx0((c95) obj4, l31Var, (kyc) obj2, q85Var, (byte) 11));
                return;
            case 6:
                pq7 pq7Var = (pq7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                d10 d10Var = (d10) obj2;
                e T = LaunchActivity.T();
                if (((Boolean) obj).booleanValue()) {
                    pq7Var.T4.add(Long.valueOf(j));
                    pq7Var.X4(true);
                    if (T != null) {
                        d61.b0(T).P(2131623982, cn.H2(cn.R2(xo6.M0(2131745127, null), -1, 2, new ti0(T, (byte) 5), null), true)).k(true);
                    }
                    zArr[0] = true;
                    d10Var.run();
                    return;
                } else if (T != null) {
                    d61.b0(T).I(2131624012, xo6.M0(2131754296, null), xo6.M0(2131754297, null)).j();
                    return;
                } else {
                    return;
                }
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str3 = (String) obj2;
                a27 a27Var = (a27) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (bitmap == null) {
                    cn.g3(new vq8(photoViewer, (byte) 15));
                    return;
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(str3));
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                    fileOutputStream.close();
                    Bitmap createBitmap = Bitmap.createBitmap(cn.M(26.0f), cn.M(26.0f), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    Paint paint = new Paint(3);
                    canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                    float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                    canvas.scale(max, max);
                    canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                    cn.g3(new sn7(photoViewer, a27Var, this.b, str3, createBitmap, (byte) 12));
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    cn.g3(new vq8(photoViewer, (byte) 16));
                    return;
                }
            case 8:
                meb mebVar = (meb) obj4;
                mebVar.e2.setLoading(false);
                rh6 rh6Var = new rh6(26, mebVar.a, mebVar.K0, mebVar.getContext(), new mx0(mebVar, (byte) 14));
                rh6Var.n1((ak1) obj);
                rh6Var.m1((TL_stories.TL_premium_boostsStatus) obj3, true);
                rh6Var.o1(j);
                TLRPC.Chat N0 = ((pq7) obj2).N0(Long.valueOf(-j));
                if (N0 != null) {
                    rh6Var.K2 = new rp0(mebVar, N0);
                }
                rh6Var.show();
                return;
            case 9:
                upb upbVar = (upb) obj4;
                kyc kycVar2 = (kyc) obj3;
                pq7 pq7Var2 = (pq7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    kycVar2.a(Boolean.FALSE);
                    return;
                }
                bk1 H0 = pq7Var2.H0();
                long j2 = this.b;
                H0.b(j2, tL_premium_boostsStatus, new xpc(upbVar, kycVar2, j2, tL_premium_boostsStatus, (byte) 10));
                kycVar2.a(Boolean.FALSE);
                return;
            default:
                upb upbVar2 = (upb) obj4;
                kyc kycVar3 = (kyc) obj3;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj2;
                ak1 ak1Var = (ak1) obj;
                if (ak1Var == null) {
                    kycVar3.a(Boolean.FALSE);
                    return;
                }
                e R = LaunchActivity.R();
                if (upbVar2.i(j)) {
                    yx9Var = new yx9(upbVar2, j, (byte) 8);
                }
                int i4 = rh6.Q2;
                if (R != null && R.getContext() != null) {
                    rh6 rh6Var2 = new rh6(18, R.getCurrentAccount(), R.getResourceProvider(), R.getContext(), R);
                    rh6Var2.n1(ak1Var);
                    rh6Var2.m1(tL_premium_boostsStatus2, true);
                    rh6Var2.o1(j);
                    rh6Var2.K2 = yx9Var;
                    rh6Var2.show();
                }
                kycVar3.a(Boolean.FALSE);
                return;
        }
    }

    public xpc(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public xpc(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public xpc(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
