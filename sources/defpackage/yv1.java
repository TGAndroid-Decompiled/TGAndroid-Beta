package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class yv1 implements ao1 {
    public final ew1 a;

    public yv1(ew1 ew1Var) {
        this.a = ew1Var;
    }

    @Override
    public final void A0(do1 do1Var) {
        wx1 wx1Var = this.a.U;
        qh7 messageObject = do1Var.getMessageObject();
        if (messageObject == null || wx1Var.k2 == null) {
            return;
        }
        if (fh2.p0(wx1Var.e)) {
            wx1Var.k2.k(qh7.y1(messageObject.k), true);
        } else {
            wx1Var.k2.k(messageObject.f2(), true);
        }
    }

    @Override
    public final void C0(yd2 yd2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        int intValue;
        tu1 tu1Var = this.a.U.fb;
        FrameLayout frameLayout = tu1Var.K;
        HashMap hashMap = tu1Var.f;
        Random random = tu1Var.h;
        ArrayList arrayList = tu1Var.J;
        if (arrayList.size() <= 12 && yd2Var.getPhotoImage().D()) {
            float f = yd2Var.getPhotoImage().R0;
            float f2 = yd2Var.getPhotoImage().Q0;
            if (f > 0.0f && f2 > 0.0f) {
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((v24) arrayList.get(i3)).p == yd2Var.getMessageObject().i1()) {
                        i++;
                        if (((v24) arrayList.get(i3)).r.x() == null || ((v24) arrayList.get(i3)).r.x().u()) {
                            return;
                        }
                    }
                    if (((v24) arrayList.get(i3)).q != null && document != null && ((v24) arrayList.get(i3)).q.id == document.id) {
                        i2++;
                    }
                }
                if (i < 4) {
                    v24 v24Var = new v24();
                    v24Var.h = true;
                    if (!v24Var.i) {
                        v24Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        v24Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                    }
                    v24Var.p = yd2Var.getMessageObject().i1();
                    v24Var.m = true;
                    ImageReceiver imageReceiver = v24Var.r;
                    imageReceiver.x0 = true;
                    int f3 = w24.f();
                    if (i2 > 0) {
                        Integer num = (Integer) hashMap.get(Long.valueOf(document.id));
                        if (num == null) {
                            intValue = 0;
                        } else {
                            intValue = num.intValue();
                        }
                        hashMap.put(Long.valueOf(document.id), Integer.valueOf((intValue + 1) % 4));
                        StringBuilder sb = new StringBuilder();
                        sb.append(intValue);
                        sb.append("_");
                        imageReceiver.y1 = bxb.j(sb, v24Var.p, "_");
                    }
                    v24Var.q = document;
                    v24Var.r.c0(tz5.d(videoSize, document), pl4.o(f3, f3, "_"), null, "tgs", tu1Var.c, 1);
                    imageReceiver.l0(Integer.MAX_VALUE);
                    imageReceiver.L(0);
                    if (imageReceiver.x() != null) {
                        if (v24Var.h) {
                            imageReceiver.x().J(0, false, true);
                        }
                        imageReceiver.x().start();
                    }
                    arrayList.add(v24Var);
                    if (tu1Var.n) {
                        imageReceiver.H();
                        imageReceiver.o0(frameLayout);
                    }
                    frameLayout.invalidate();
                }
            }
        }
    }

    @Override
    public final void K(do1 do1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.U.u6(do1Var, reactionCount, z, f, f2);
    }

    @Override
    public final void L(do1 do1Var, int i) {
        gs7 gs7Var = new gs7(this, do1Var, i, (byte) 13);
        wx1 wx1Var = this.a.U;
        if (wx1Var.H0.R) {
            wx1Var.Ub(false, true, true);
            cn.h3(gs7Var, 80L);
            return;
        }
        gs7Var.run();
    }

    @Override
    public final void M0(do1 do1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        wx1 wx1Var = this.a.U;
        if (str == null) {
            i = ((e) wx1Var).currentAccount;
            n19 n19Var = new n19(wx1Var, i, wx1Var.j(), new s75(tL_premiumGiftOption), null, wx1Var.Ma);
            n19Var.D2 = false;
            n19Var.W1 = do1Var.getMessageObject().Z3();
            wx1Var.showDialog(n19Var);
            return;
        }
        b(do1Var);
        j31 j31Var = wx1Var.Jc;
        a29 a29Var = a29.M2;
        t55.V0(LaunchActivity.R(), str, j31Var);
    }

    @Override
    public final boolean X0(do1 do1Var, float f, float f2) {
        boolean z;
        wx1 wx1Var = this.a.U;
        z = ((e) wx1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return wx1Var.e6(do1Var, false, false, f, f2, true, true, false);
    }

    @Override
    public final long a() {
        return 0L;
    }

    public final void b(do1 do1Var) {
        vv1 vv1Var;
        wx1 wx1Var = this.a.U;
        j31 j31Var = wx1Var.Jc;
        if (j31Var != null) {
            j31Var.a(true);
        }
        if (do1Var.getMessageObject() == null) {
            vv1Var = null;
        } else {
            vv1Var = new vv1(this, do1Var);
        }
        wx1Var.Jc = vv1Var;
    }

    @Override
    public final long c() {
        return this.a.U.c();
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final void l(do1 do1Var) {
        wt1 wt1Var;
        wx1 wx1Var = this.a.U;
        qh7 messageObject = do1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        tt1 tt1Var = wx1Var.E0;
        if (tt1Var != null && (wt1Var = wx1Var.G0) != null && wt1Var.y < 0) {
            int childCount = tt1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = wx1Var.E0.getChildAt(childCount);
                wx1Var.E0.getClass();
                if (RecyclerView.U(childAt) >= 0 && lje.d(childAt)) {
                    wx1Var.o7(childAt);
                    break;
                }
                childCount--;
            }
        }
        wx1Var.od(messageObject, false);
    }

    @Override
    public final void n(do1 do1Var, String str) {
        b(do1Var);
        wx1 wx1Var = this.a.U;
        t55.V0(wx1Var, str, wx1Var.Jc);
    }

    @Override
    public final void p(do1 do1Var, int i, int i2) {
        ys1 ys1Var = new ys1(this, do1Var, i, i2, (byte) 1);
        wx1 wx1Var = this.a.U;
        if (wx1Var.H0.R) {
            wx1Var.Ub(false, true, true);
            cn.h3(ys1Var, 80L);
            return;
        }
        ys1Var.run();
    }

    @Override
    public final void p0(long j) {
        wx1 wx1Var = this.a.U;
        int i = wx1.Xd;
        wx1Var.Ma(j);
    }

    @Override
    public final void r(do1 do1Var) {
        TLRPC.VideoSize videoSize;
        TLRPC.VideoSize videoSize2;
        File L;
        boolean z;
        int i;
        TLRPC.WallPaperSettings wallPaperSettings;
        TLRPC.WallPaper wallPaper;
        String str;
        qh7 messageObject = do1Var.getMessageObject();
        PhotoViewer r0 = PhotoViewer.r0();
        wx1 wx1Var = this.a.U;
        r0.U1(null, wx1Var, wx1Var.Ma);
        boolean z2 = false;
        TLRPC.PhotoSize y = mk4.y(messageObject.p0, 640, false, null, false);
        if (do1Var.getMessageObject().D == 24) {
            nvb orCreateStoryViewer = wx1Var.getOrCreateStoryViewer();
            tt1 tt1Var = wx1Var.E0;
            orCreateStoryViewer.getClass();
            qh7 messageObject2 = do1Var.getMessageObject();
            if (wx1Var.getParentActivity() != null && messageObject2.D == 24) {
                TLRPC.MessageMedia messageMedia = messageObject2.k.media;
                TL_stories.StoryItem storyItem = messageMedia.storyItem;
                storyItem.dialogId = im3.n(messageMedia.peer);
                storyItem.messageId = messageObject2.i1();
                orCreateStoryViewer.J(wx1Var.getParentActivity(), messageObject2.k.media.storyItem, cpb.a(tt1Var));
            }
        } else if (do1Var.getMessageObject().D == 22) {
            i = ((e) wx1Var).currentAccount;
            cq7 w1 = cq7.w1(i);
            if (do1Var.g0() && messageObject.i1() < 0 && (str = w1.O2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
                y6c y6cVar = w1.P2;
                if (y6cVar != null) {
                    if (y6cVar.s != null) {
                        for (int i2 = 0; i2 < w1.P2.s.size(); i2++) {
                            ConnectionsManager.getInstance(w1.currentAccount).cancelRequest(((Integer) w1.P2.s.get(i2)).intValue(), true);
                        }
                    }
                    mk4.I(w1.currentAccount).b(w1.O2, false);
                    long j = w1.P2.n;
                    int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i3 != 0) {
                        if (i3 >= 0) {
                            TLRPC.UserFull c2 = w1.c2(j);
                            if (c2 != null) {
                                c2.wallpaper = w1.P2.t;
                                v28.f(w1.currentAccount).k(70, Long.valueOf(w1.P2.n), c2);
                            }
                        } else {
                            TLRPC.ChatFull P0 = w1.P0(-j);
                            if (P0 != null) {
                                P0.wallpaper = w1.P2.t;
                                v28 f = v28.f(w1.currentAccount);
                                Boolean bool = Boolean.FALSE;
                                f.k(33, P0, 0, bool, bool);
                            }
                        }
                    }
                    w1.P2 = null;
                    w1.O2 = null;
                }
                wx1Var.jb(messageObject);
            } else if (do1Var.R()) {
                TLRPC.MessageAction messageAction = messageObject.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
                    TLRPC.WallPaper wallPaper2 = ((TLRPC.TL_messageActionSetChatWallPaper) messageAction).wallpaper;
                    if (!wallPaper2.pattern && wallPaper2.document != null) {
                        wallPaper = wallPaper2;
                    } else {
                        String str2 = wallPaper2.slug;
                        TLRPC.WallPaperSettings wallPaperSettings2 = wallPaper2.settings;
                        qid qidVar = new qid(str2, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, cn.u1(wallPaperSettings2.rotation, false), wallPaperSettings.intensity / 100.0f, wallPaper2.settings.motion);
                        wallPaper = qidVar;
                        if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                            qidVar.g = (TLRPC.TL_wallPaper) wallPaper2;
                            wallPaper = qidVar;
                        }
                    }
                    boolean o = d7c.I.o();
                    i9c i9cVar = new i9c(wallPaper, wx1Var, o);
                    TLRPC.WallPaperSettings wallPaperSettings3 = wallPaper2.settings;
                    if (wallPaperSettings3 != null) {
                        boolean z3 = wallPaperSettings3.blur;
                        boolean z4 = wallPaperSettings3.motion;
                        i9cVar.K1 = z3;
                        i9cVar.J1 = z4;
                        i9cVar.s1 = wallPaperSettings3.intensity / 100.0f;
                    }
                    i9cVar.v0 = messageObject;
                    i9cVar.p1(qh7.E0(messageObject.k));
                    i9cVar.a.a = wx1Var.Ma;
                    i9cVar.u1 = new j9c(wx1Var, o);
                    wx1Var.presentFragment(i9cVar);
                }
            } else {
                wx1Var.lc();
            }
        } else {
            ArrayList<TLRPC.VideoSize> arrayList = messageObject.k.action.photo.video_sizes;
            if (arrayList != null && !arrayList.isEmpty()) {
                videoSize = mk4.z(1000, messageObject.k.action.photo.video_sizes);
                ArrayList<TLRPC.VideoSize> arrayList2 = messageObject.k.action.photo.video_sizes;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    if ((arrayList2.get(i4) instanceof TLRPC.TL_videoSizeEmojiMarkup) || (arrayList2.get(i4) instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                        videoSize2 = arrayList2.get(i4);
                        break;
                    }
                }
                videoSize2 = null;
            } else {
                videoSize = null;
                videoSize2 = null;
            }
            if (do1Var.getMessageObject().D == 21 && !messageObject.a4()) {
                if (!messageObject.q) {
                    if (videoSize2 != null) {
                        i06 i06Var = new i06(0, true, true);
                        i06Var.a = wx1Var;
                        i06Var.d();
                        i06Var.c.s1.Q0(null, videoSize2, 0L);
                        i06Var.b = new tq1(wx1Var, new TLRPC.FileLocation[1], new TLRPC.FileLocation[1], wx1Var.getUserConfig().e(), (byte) 6);
                        return;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    tz5.j(videoSize, messageObject.k.action.photo);
                    mk4 fileLoader = wx1Var.getFileLoader();
                    if (videoSize == null) {
                        TLRPC.Photo photo = messageObject.k.action.photo;
                        fileLoader.getClass();
                        L = mk4.L(photo);
                    } else {
                        fileLoader.getClass();
                        L = mk4.L(videoSize);
                    }
                    File file = new File(mk4.B(4), L.getName());
                    if (!L.exists()) {
                        if (file.exists()) {
                            L = file;
                        } else {
                            return;
                        }
                    }
                    l17 l17Var = new l17(0, L.getAbsolutePath(), 0, false, 0, 0);
                    l17Var.a = wx1Var.e0.getFieldText();
                    if (videoSize != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    l17Var.b = z;
                    arrayList3.add(l17Var);
                    PhotoViewer.r0().p1(arrayList3, 0, 1, false, new xv1(this, messageObject, l17Var), null);
                    if (l17Var.b) {
                        PhotoViewer.r0().Y1(uo6.M0(2131743821, null));
                    } else {
                        PhotoViewer.r0().Y1(uo6.M0(2131743824, null));
                    }
                    g06 g06Var = new g06(1, wx1Var.getUserConfig().f());
                    if (videoSize != null) {
                        z2 = true;
                    }
                    g06Var.e = z2;
                    g06Var.b = wx1Var.getMessagesController().b2(Long.valueOf(wx1Var.p6));
                    PhotoViewer.r0().H1(g06Var);
                }
            } else if (videoSize != null) {
                PhotoViewer.r0().l1(videoSize.location, tz5.j(videoSize, messageObject.k.action.photo), wx1Var.ob);
                if (do1Var.getMessageObject().D == 21) {
                    PhotoViewer.r0().Y1(uo6.M0(2131743821, null));
                }
            } else if (y != null) {
                PhotoViewer.r0().l1(y.location, tz5.i(y, messageObject.k.action.photo), wx1Var.ob);
                if (do1Var.getMessageObject().D == 21) {
                    PhotoViewer.r0().Y1(uo6.M0(2131743824, null));
                }
            } else {
                PhotoViewer.r0().m1(messageObject, null, 0L, 0L, 0L, wx1Var.ob);
            }
        }
    }

    @Override
    public final void t0(do1 do1Var) {
        wx1 wx1Var = this.a.U;
        qh7 messageObject = do1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !do1Var.getMessageObject().a4() && do1Var.getMessageObject().k5() && do1Var.getMessageObject().e3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wx1Var.getResourceProvider(), wx1Var.getParentActivity());
            String M0 = uo6.M0(2131745848, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131745849, null);
            alertDialog$Builder.j(uo6.M0(2131745885, null), new ye1(this, (byte) 13));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            wx1Var.showDialog(efVar);
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                f8c.X(textView, d7c.k7, wx1Var.getResourceProvider());
            }
        }
    }

    @Override
    public final e x() {
        return this.a.U;
    }

    @Override
    public final void y0(do1 do1Var) {
        wx1 wx1Var = this.a.U;
        if (wx1Var.E0 != null && wx1Var.H0 != null) {
            ViewParent parent = do1Var.getParent();
            tt1 tt1Var = wx1Var.E0;
            if (parent == tt1Var) {
                tt1Var.getClass();
                int U = RecyclerView.U(do1Var);
                if (U != -1) {
                    wx1Var.H0.g(U);
                }
            }
        }
    }

    @Override
    public final void C(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }
}
