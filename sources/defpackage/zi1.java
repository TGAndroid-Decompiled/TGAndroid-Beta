package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class zi1 implements Runnable {
    public final byte a;
    public final TLRPC.PhotoSize b;
    public final TLRPC.InputFile c;
    public final TLRPC.InputFile d;
    public final TLRPC.VideoSize e;
    public final TLRPC.PhotoSize f;
    public final double h;
    public final String n;
    public final rr5 r;

    public zi1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, String str, double d, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = (rr5) eVar;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.n = str;
        this.h = d;
        this.b = photoSize;
        this.f = photoSize2;
    }

    @Override
    public final void run() {
        long j;
        byte b = this.a;
        double d = this.h;
        String str = this.n;
        TLRPC.VideoSize videoSize = this.e;
        TLRPC.InputFile inputFile = this.d;
        TLRPC.InputFile inputFile2 = this.c;
        TLRPC.PhotoSize photoSize = this.f;
        TLRPC.PhotoSize photoSize2 = this.b;
        rr5 rr5Var = this.r;
        switch (b) {
            case 0:
                hj1 hj1Var = (hj1) rr5Var;
                if (inputFile2 == null && inputFile == null) {
                    TLRPC.FileLocation fileLocation = photoSize2.location;
                    hj1Var.E = fileLocation;
                    hj1Var.F = photoSize.location;
                    hj1Var.f.n(cr5.e(fileLocation), "50_50", hj1Var.w, null);
                    hj1Var.j0(true, false);
                    return;
                }
                hj1Var.n0 = inputFile2;
                hj1Var.o0 = inputFile;
                hj1Var.p0 = videoSize;
                hj1Var.q0 = str;
                hj1Var.r0 = d;
                if (hj1Var.s0) {
                    pd pdVar = hj1Var.w0;
                    if (pdVar != null) {
                        try {
                            pdVar.dismiss();
                            hj1Var.w0 = null;
                        } catch (Exception e) {
                            ue4.g(e, true);
                        }
                    }
                    hj1Var.m0(false);
                    hj1Var.t0 = false;
                    hj1Var.a.performClick();
                }
                hj1Var.j0(false, true);
                hj1Var.n.setImageDrawable(null);
                return;
            case 1:
                ua2 ua2Var = (ua2) rr5Var;
                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                ua2Var.v0 = fileLocation2;
                TLRPC.InputFile inputFile3 = this.c;
                TLRPC.InputFile inputFile4 = this.d;
                TLRPC.VideoSize videoSize2 = this.e;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    jc0 jc0Var = ua2Var.e;
                    cr5 e2 = cr5.e(fileLocation2);
                    oc0 oc0Var = ua2Var.r;
                    Object obj = ua2Var.D0;
                    if (obj == null) {
                        obj = ua2Var.x0;
                    }
                    jc0Var.n(e2, "50_50", oc0Var, obj);
                    ua2Var.c0.o(2131232055, of6.M0(2131752170, "ChatSetNewPhoto"), true);
                    if (ua2Var.S0 == null) {
                        ua2Var.S0 = new k79(2131623965, ol.M(50.0f), ol.M(50.0f), false, null);
                    }
                    ua2Var.c0.e.setTranslationX(-ol.M(8.0f));
                    ua2Var.c0.e.setAnimation(ua2Var.S0);
                    ua2Var.s0(true, false);
                    return;
                }
                int i = (ua2Var.C0 > 0L ? 1 : (ua2Var.C0 == 0L ? 0 : -1));
                double d2 = this.h;
                if (i != 0) {
                    TLRPC.User user = ua2Var.D0;
                    if (user != null) {
                        user.photo = new TLRPC.TL_userProfilePhoto();
                        TLRPC.UserProfilePhoto userProfilePhoto = ua2Var.D0.photo;
                        if (inputFile3 != null) {
                            j = inputFile3.id;
                        } else if (inputFile4 != null) {
                            j = inputFile4.id;
                        } else {
                            j = 0;
                        }
                        userProfilePhoto.photo_id = j;
                        userProfilePhoto.photo_big = photoSize.location;
                        userProfilePhoto.photo_small = photoSize2.location;
                        ua2Var.getMessagesController().h4(ua2Var.D0, true, false);
                    }
                    TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
                    if (inputFile3 != null) {
                        tL_photos_uploadProfilePhoto.file = inputFile3;
                        tL_photos_uploadProfilePhoto.flags |= 1;
                    }
                    if (inputFile4 != null) {
                        tL_photos_uploadProfilePhoto.video = inputFile4;
                        int i2 = tL_photos_uploadProfilePhoto.flags;
                        tL_photos_uploadProfilePhoto.video_start_ts = d2;
                        tL_photos_uploadProfilePhoto.flags = i2 | 6;
                    }
                    if (videoSize2 != null) {
                        tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                        tL_photos_uploadProfilePhoto.flags |= 16;
                    }
                    tL_photos_uploadProfilePhoto.bot = ua2Var.getMessagesController().q1(ua2Var.D0);
                    tL_photos_uploadProfilePhoto.flags |= 32;
                    ua2Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new na2(ua2Var, (byte) 1));
                } else {
                    ua2Var.getMessagesController().z(ua2Var.w0, null, inputFile3, inputFile4, videoSize2, d2, this.n, photoSize2.location, photoSize.location, null);
                }
                if (ua2Var.N0) {
                    try {
                        pd pdVar2 = ua2Var.b;
                        if (pdVar2 != null && pdVar2.isShowing()) {
                            ua2Var.b.dismiss();
                            ua2Var.b = null;
                        }
                    } catch (Exception e3) {
                        ue4.g(e3, true);
                    }
                    ua2Var.O0 = false;
                    ua2Var.a.performClick();
                }
                ua2Var.s0(false, true);
                return;
            case 2:
                np2 np2Var = (np2) rr5Var;
                TLRPC.FileLocation fileLocation3 = photoSize2.location;
                np2Var.H = fileLocation3;
                TLRPC.InputFile inputFile5 = this.c;
                TLRPC.InputFile inputFile6 = this.d;
                TLRPC.VideoSize videoSize3 = this.e;
                if (inputFile5 == null && inputFile6 == null && videoSize3 == null) {
                    np2Var.x.n(cr5.e(fileLocation3), "50_50", np2Var.F, np2Var.J);
                    np2Var.f0(true, false);
                } else {
                    np2Var.getMessagesController().z(np2Var.c, null, inputFile5, inputFile6, videoSize3, this.h, this.n, photoSize2.location, photoSize.location, null);
                    np2Var.f0(false, true);
                }
                np2Var.e.g3.O(true);
                return;
            case 3:
                nc5 nc5Var = (nc5) rr5Var;
                long j2 = nc5Var.e;
                dd5 dd5Var = nc5Var.f;
                k5 k5Var = dd5Var.j1;
                TLRPC.InputFile inputFile7 = this.c;
                TLRPC.InputFile inputFile8 = this.d;
                TLRPC.VideoSize videoSize4 = this.e;
                if (inputFile7 == null && inputFile8 == null && videoSize4 == null) {
                    nc5Var.c = photoSize2.location;
                    TLRPC.FileLocation fileLocation4 = photoSize.location;
                    nc5Var.b = fileLocation4;
                    cr5 e4 = cr5.e(fileLocation4);
                    nc5Var.d = e4;
                    dd5Var.h1.A(e4, cr5.e(nc5Var.c));
                    ol.W3(dd5Var.F1);
                    return;
                }
                int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                double d3 = this.h;
                String str2 = this.n;
                if (i3 > 0) {
                    TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto2 = new TLRPC.TL_photos_uploadProfilePhoto();
                    if (inputFile7 != null) {
                        tL_photos_uploadProfilePhoto2.file = inputFile7;
                        tL_photos_uploadProfilePhoto2.flags |= 1;
                    }
                    if (inputFile8 != null) {
                        tL_photos_uploadProfilePhoto2.video = inputFile8;
                        int i4 = tL_photos_uploadProfilePhoto2.flags;
                        tL_photos_uploadProfilePhoto2.video_start_ts = d3;
                        tL_photos_uploadProfilePhoto2.flags = i4 | 6;
                    }
                    if (videoSize4 != null) {
                        tL_photos_uploadProfilePhoto2.video_emoji_markup = videoSize4;
                        tL_photos_uploadProfilePhoto2.flags |= 16;
                    }
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_photos_uploadProfilePhoto2, new py3(nc5Var, str2, (byte) 9));
                    return;
                }
                yg7.s1(k5Var.a).z(-j2, null, inputFile7, inputFile8, videoSize4, d3, str2, photoSize2.location, photoSize.location, new ul4(nc5Var, (byte) 29));
                return;
            case 4:
                rg5 rg5Var = (rg5) rr5Var;
                if (inputFile2 == null && inputFile == null && videoSize == null) {
                    TLRPC.FileLocation fileLocation5 = photoSize2.location;
                    rg5Var.E = fileLocation5;
                    rg5Var.F = photoSize.location;
                    rg5Var.d.n(cr5.e(fileLocation5), "50_50", rg5Var.r, null);
                    rg5Var.e0(true, false);
                    return;
                }
                rg5Var.G = inputFile2;
                rg5Var.H = inputFile;
                rg5Var.I = videoSize;
                rg5Var.J = str;
                rg5Var.K = d;
                if (rg5Var.M) {
                    rg5Var.getMessagesController().S(rg5Var.c.getText().toString(), rg5Var.L, null, rg5Var.Q, rg5Var.T, rg5Var.V, rg5Var.U, rg5Var.X, rg5Var);
                }
                rg5Var.e0(false, true);
                rg5Var.f.setImageDrawable(null);
                return;
            case 5:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) rr5Var).C2(this.c, this.d, this.e, this.h, this.n, this.b, this.f);
                return;
            default:
                ((fha) rr5Var).f0(this.c, this.d, this.e, this.h, this.n, this.b, this.f);
                return;
        }
    }

    public zi1(np2 np2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 2;
        this.r = np2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.f = photoSize2;
    }

    public zi1(rr5 rr5Var, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = rr5Var;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.b = photoSize;
        this.f = photoSize2;
    }

    public zi1(ua2 ua2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        this.a = (byte) 1;
        this.r = ua2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }
}
