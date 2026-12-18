package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;
public final class z69 extends d6 {
    public final Context a;
    public final ProfileActivity b;

    public z69(ProfileActivity profileActivity, Context context) {
        this.b = profileActivity;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        TLRPC.EncryptedChat encryptedChat;
        long j;
        int i2;
        ?? r6;
        int i3;
        int i4;
        String str;
        int i5;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        int i6;
        Integer num;
        int i7;
        boolean z;
        int i8;
        int i9;
        int i10;
        String str2;
        int i11;
        hya hyaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                s59 s59Var = profileActivity.R;
                if (s59Var != null && (hyaVar = s59Var.z0) != null && hyaVar.s0) {
                    profileActivity.X3();
                    return;
                } else {
                    profileActivity.finishFragment();
                    return;
                }
            }
            boolean z2 = false;
            if (i == 2) {
                profileActivity.j3(false);
            } else if (i == 1) {
                TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X1.id);
                bundle.putBoolean("addContact", true);
                yx2 yx2Var = new yx2(bundle, profileActivity.D0);
                yx2Var.S = new p59(profileActivity, X1);
                profileActivity.presentFragment(yx2Var);
            } else {
                String str3 = null;
                if (i == 3) {
                    Bundle k = nk4.k(3, "onlySelect", "dialogsType", true);
                    k.putString("selectAlertString", on6.M0(2131745228, null));
                    k.putString("selectAlertStringGroup", on6.M0(2131745229, null));
                    bp3 bp3Var = new bp3(k);
                    bp3Var.H2 = profileActivity;
                    profileActivity.presentFragment(bp3Var);
                } else if (i == 4) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", profileActivity.h1);
                    profileActivity.presentFragment(new yx2(bundle2, profileActivity.D0));
                } else if (i == 5) {
                    TLRPC.User X12 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.h1));
                    if (X12 != null && profileActivity.getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                        String M0 = on6.M0(2131751511, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M0;
                        eeVar.X = on6.M0(2131754088, null);
                        alertDialog$Builder.j(on6.M0(2131751557, null), new kk8(this, X12, (byte) 16));
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        profileActivity.showDialog(eeVar);
                        TextView textView = (TextView) eeVar.d(-1);
                        if (textView != null) {
                            m7c.X(textView, j6c.k7, profileActivity.D0);
                        }
                    }
                } else if (i == 7) {
                    profileActivity.d3(false);
                } else if (i == 45) {
                    profileActivity.d3(true);
                } else if (i == 46) {
                    if (!profileActivity.getUserConfig().p()) {
                        Activity parentActivity = profileActivity.getParentActivity();
                        i11 = ((e) profileActivity).currentAccount;
                        new m09(profileActivity, parentActivity, i11, false, 41, false, null).show();
                        return;
                    }
                    f6c f6cVar = profileActivity.D0;
                    pr8 pr8Var = new pr8(this, (byte) 24);
                    Pattern pattern = ek.a;
                    Context context = this.a;
                    if (context != null) {
                        boolean[] zArr = new boolean[1];
                        jz0 i12 = le9.i(1, null, context, false);
                        wy0 wy0Var = i12.z0;
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        ?? imageView = new ImageView(context);
                        linearLayout.addView((View) imageView, zdf.t(110, 110, 17, 0, 21, 0, 11));
                        imageView.f(2131624192, 110, 110, null);
                        imageView.setAutoRepeat(false);
                        imageView.d();
                        TextView textView2 = new TextView(context);
                        textView2.setTypeface(cm.o());
                        textView2.setGravity(17);
                        textView2.setText(on6.M0(2131751381, null));
                        textView2.setTextSize(1, 20.0f);
                        int i13 = j6c.A6;
                        m7c.X(textView2, i13, f6cVar);
                        linearLayout.addView(textView2, zdf.t(-1, -2, 17, 20, 0, 20, 14));
                        n09 n09Var = new n09(context, f6cVar);
                        n09Var.a.l(on6.M0(2131751380, null), false);
                        n09Var.b.setText(on6.M0(2131751377, null));
                        n09Var.d.setVisibility(8);
                        ImageView imageView2 = n09Var.c;
                        imageView2.setImageResource(2131231859);
                        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                        m7c.s(imageView2, i13, f6cVar, mode);
                        linearLayout.addView(n09Var, zdf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        n09 n09Var2 = new n09(context, f6cVar);
                        n09Var2.a.l(on6.M0(2131751379, null), false);
                        n09Var2.b.setText(on6.M0(2131751376, null));
                        n09Var2.d.setVisibility(8);
                        ImageView imageView3 = n09Var2.c;
                        imageView3.setImageResource(2131231891);
                        m7c.s(imageView3, i13, f6cVar, mode);
                        linearLayout.addView(n09Var2, zdf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                        n09 n09Var3 = new n09(context, f6cVar);
                        n09Var3.a.l(on6.M0(2131751378, null), false);
                        n09Var3.b.setText(on6.M0(2131751375, null));
                        n09Var3.d.setVisibility(8);
                        ImageView imageView4 = n09Var3.c;
                        imageView4.setImageResource(2131231800);
                        m7c.s(imageView4, i13, f6cVar, mode);
                        linearLayout.addView(n09Var3, zdf.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                        f71 f71Var = new f71(f6cVar, context, true);
                        f71Var.setOnClickListener(new s(zArr, wy0Var, (byte) 16));
                        f71Var.f();
                        f71Var.i(on6.M0(2131751382, null), false, true);
                        linearLayout.addView(f71Var, zdf.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                        i12.Q = linearLayout;
                        i12.show();
                        i12.m(new fi2(zArr, pr8Var, (byte) 24));
                    }
                } else if (i == 47) {
                    profileActivity.getMessagesController().s5(profileActivity.h1, 0, false, new es2(profileActivity, false, (byte) 1));
                } else if (i == 23) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                    String J0 = on6.J0(1, "DeleteTopics");
                    ee eeVar2 = alertDialog$Builder2.a;
                    eeVar2.V = J0;
                    i10 = ((e) profileActivity).currentAccount;
                    TLRPC.TL_forumTopic f = ep7.s1(i10).m4.f(profileActivity.i1, profileActivity.j1);
                    if (f == null) {
                        str2 = "topic";
                    } else {
                        str2 = f.title;
                    }
                    eeVar2.X = on6.a0("DeleteSelectedTopic", null, 2131751457, str2);
                    alertDialog$Builder2.j(on6.M0(2131751557, null), new wd(this) {
                        public final z69 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void p(defpackage.ee r13, int r14) {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.x69.p(ee, int):void");
                        }
                    });
                    alertDialog$Builder2.g(on6.M0(2131752564, null), new ce8((byte) 16));
                    eeVar2.show();
                    TextView textView3 = (TextView) eeVar2.d(-1);
                    if (textView3 != null) {
                        m7c.X(textView3, j6c.k7, null);
                    }
                } else if (i == 24) {
                    or9.A0(profileActivity.a(), profileActivity);
                } else if (i == 12) {
                    if (profileActivity.t1) {
                        profileActivity.presentFragment(qgc.m0(profileActivity.i1, profileActivity.j1));
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    long j2 = profileActivity.i1;
                    if (j2 != 0) {
                        bundle3.putLong("chat_id", j2);
                    } else if (profileActivity.v2) {
                        bundle3.putLong("user_id", profileActivity.h1);
                    }
                    ic2 ic2Var = new ic2(bundle3);
                    TLRPC.ChatFull chatFull = profileActivity.y2;
                    if (chatFull != null) {
                        ic2Var.x0(chatFull);
                    } else {
                        ic2Var.y0(profileActivity.z2);
                    }
                    profileActivity.presentFragment(ic2Var);
                } else if (i == 41) {
                    profileActivity.presentFragment(new UserInfoActivity());
                } else if (i == 9) {
                    TLRPC.User X13 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.h1));
                    if (X13 != null) {
                        Bundle k2 = nk4.k(2, "onlySelect", "dialogsType", true);
                        k2.putBoolean("resetDelegate", false);
                        k2.putBoolean("closeFragment", false);
                        bp3 bp3Var2 = new bp3(k2);
                        bp3Var2.H2 = new xj8(this, X13, bp3Var2, (byte) 3);
                        profileActivity.presentFragment(bp3Var2);
                    }
                } else if (i == 10) {
                    profileActivity.o3();
                } else if (i == 14) {
                    try {
                        if (profileActivity.H2 != null) {
                            j = gl3.E(encryptedChat.id);
                        } else {
                            j = profileActivity.h1;
                            if (j == 0) {
                                long j3 = profileActivity.i1;
                                if (j3 != 0) {
                                    j = -j3;
                                } else {
                                    return;
                                }
                            }
                        }
                        l47 mediaDataController = profileActivity.getMediaDataController();
                        Pattern pattern2 = l47.X1;
                        mediaDataController.z0(j, 0, null);
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                } else {
                    if (i != 15) {
                        if (i == 16) {
                            i2 = 16;
                        } else if (i == 17) {
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", profileActivity.i1);
                            bundle4.putInt("type", 2);
                            bundle4.putBoolean("open_search", true);
                            mj2 mj2Var = new mj2(bundle4);
                            mj2Var.J0(profileActivity.y2);
                            profileActivity.presentFragment(mj2Var);
                            return;
                        } else if (i == 18) {
                            profileActivity.r3();
                            return;
                        } else if (i == 19) {
                            profileActivity.presentFragment(njb.l0(profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.i1)), false));
                            return;
                        } else if (i == 22) {
                            profileActivity.u3();
                            return;
                        } else if (i == 38) {
                            profileActivity.l3();
                            return;
                        } else if (i == 48) {
                            ffd ffdVar = new ffd(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.h1)));
                            ffdVar.j0 = true;
                            profileActivity.presentFragment(ffdVar);
                            return;
                        } else if (i == 39) {
                            Bundle j4 = le9.j(2, "type");
                            j4.putLong("dialog_id", -profileActivity.i1);
                            uy6 uy6Var = new uy6(j4, null);
                            uy6Var.c = profileActivity.y2;
                            profileActivity.presentFragment(uy6Var);
                            return;
                        } else if (i == 20) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                            String M02 = on6.M0(2131754063, null);
                            ee eeVar3 = alertDialog$Builder3.a;
                            eeVar3.V = M02;
                            eeVar3.X = on6.M0(2131754064, null);
                            alertDialog$Builder3.j(on6.M0(2131744439, null), new wd(this) {
                                public final z69 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void p(defpackage.ee r13, int r14) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.x69.p(ee, int):void");
                                }
                            });
                            alertDialog$Builder3.g(on6.M0(2131752564, null), null);
                            profileActivity.showDialog(eeVar3);
                            return;
                        } else if (i == 44) {
                            i9 = ((e) profileActivity).currentAccount;
                            tv0.l(i9, profileActivity.h1);
                            return;
                        } else if (i == 21) {
                            if (profileActivity.getParentActivity() != null) {
                                if ((Build.VERSION.SDK_INT <= 28 || g31.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                    profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                    return;
                                }
                                e69 e69Var = profileActivity.r0;
                                qy5 D = e69Var.D(e69Var.getRealPosition());
                                if (D != null) {
                                    if (D.p == 2) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    i8 = ((e) profileActivity).currentAccount;
                                    kj4.H(i8);
                                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = D.f;
                                    if (z) {
                                        str3 = "mp4";
                                    }
                                    File L = kj4.L(tL_fileLocationToBeDeprecated2, str3, true, true);
                                    if (z && !L.exists()) {
                                        L = new File(kj4.A(0), kj4.s("mp4", D.f));
                                    }
                                    if (L.exists()) {
                                        MediaController.b0(L.toString(), profileActivity.getParentActivity(), 0, null, null, new va((byte) 5, this, z));
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        } else if (i == 30) {
                            profileActivity.presentFragment(new UserInfoActivity());
                            return;
                        } else if (i == 40) {
                            qj8 qj8Var = new qj8();
                            qj8Var.L = profileActivity;
                            profileActivity.presentFragment(qj8Var);
                            return;
                        } else if (i == 42) {
                            TLRPC.User X14 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.h1));
                            if (cm.g(profileActivity.getMessagesController().S2 + "/" + muc.p(X14))) {
                                d51.b0(profileActivity).k(false).j();
                                return;
                            }
                            return;
                        } else if (i == 43) {
                            profileActivity.presentFragment(new ch1(null));
                            return;
                        } else if (i == 31) {
                            profileActivity.presentFragment(new e(null));
                            return;
                        } else if (i == 33) {
                            int realPosition = profileActivity.r0.getRealPosition();
                            TLRPC.Photo F = profileActivity.r0.F(realPosition);
                            if (F != null) {
                                e69 e69Var2 = profileActivity.r0;
                                ArrayList arrayList = e69Var2.f1;
                                ArrayList arrayList2 = e69Var2.e1;
                                ArrayList arrayList3 = e69Var2.d1;
                                ArrayList arrayList4 = e69Var2.c1;
                                ArrayList arrayList5 = e69Var2.a1;
                                ArrayList arrayList6 = e69Var2.Y0;
                                ArrayList arrayList7 = e69Var2.b1;
                                ArrayList arrayList8 = e69Var2.Z0;
                                no7 no7Var = e69Var2.W0;
                                if (no7Var != null) {
                                    no7Var.c(realPosition);
                                } else if (realPosition > 0 && realPosition < arrayList8.size()) {
                                    e69Var2.g1++;
                                    arrayList8.remove(realPosition);
                                    arrayList8.add(0, (TLRPC.Photo) arrayList8.get(realPosition));
                                    arrayList6.remove(realPosition);
                                    arrayList6.add(0, (String) arrayList6.get(realPosition));
                                    ArrayList arrayList9 = e69Var2.X0;
                                    arrayList9.add(0, (String) arrayList9.remove(realPosition));
                                    arrayList5.remove(realPosition);
                                    arrayList5.add(0, (qy5) arrayList5.get(realPosition));
                                    arrayList7.remove(realPosition);
                                    arrayList7.add(0, (qy5) arrayList7.get(realPosition));
                                    arrayList4.remove(realPosition);
                                    arrayList4.add(0, (qy5) arrayList4.get(realPosition));
                                    arrayList3.remove(realPosition);
                                    arrayList3.add(0, (rwc) arrayList3.get(realPosition));
                                    arrayList2.remove(realPosition);
                                    arrayList2.add(0, (Integer) arrayList2.get(realPosition));
                                    arrayList.remove(realPosition);
                                    arrayList.add(0, (Float) arrayList.get(realPosition));
                                    e69Var2.T0 = (qy5) arrayList7.get(0);
                                }
                                TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
                                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                tL_photos_updateProfilePhoto.id = tL_inputPhoto;
                                tL_inputPhoto.id = F.id;
                                tL_inputPhoto.access_hash = F.access_hash;
                                tL_inputPhoto.file_reference = F.file_reference;
                                ztc userConfig = profileActivity.getUserConfig();
                                profileActivity.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new nh8(this, userConfig, F, (byte) 8));
                                UndoView undoView = profileActivity.P;
                                long j5 = profileActivity.h1;
                                if (F.video_sizes.isEmpty()) {
                                    num = null;
                                } else {
                                    num = 1;
                                }
                                undoView.m(j5, num, 22);
                                TLRPC.User X15 = profileActivity.getMessagesController().X1(Long.valueOf(userConfig.n));
                                TLRPC.PhotoSize x = kj4.x(F.sizes, 800, false, null, false);
                                if (X15 != null) {
                                    TLRPC.PhotoSize x2 = kj4.x(F.sizes, 90, false, null, false);
                                    TLRPC.UserProfilePhoto userProfilePhoto = X15.photo;
                                    userProfilePhoto.photo_id = F.id;
                                    userProfilePhoto.photo_small = x2.location;
                                    userProfilePhoto.photo_big = x.location;
                                    userConfig.v(X15);
                                    userConfig.u(true);
                                    i7 = ((e) profileActivity).currentAccount;
                                    v18.f(i7).k(v18.l0, new Object[0]);
                                    profileActivity.w4(true);
                                }
                                e69 e69Var3 = profileActivity.r0;
                                e69Var3.H0.g();
                                e69Var3.L();
                                return;
                            }
                            return;
                        } else if (i == 34) {
                            i3 = ((e) profileActivity).currentAccount;
                            if (ep7.s1(i3).x2()) {
                                i6 = ((e) profileActivity).currentAccount;
                                i5.b(i6);
                                return;
                            }
                            int realPosition2 = profileActivity.r0.getRealPosition();
                            qy5 D2 = profileActivity.r0.D(realPosition2);
                            if (D2 != null) {
                                i4 = ((e) profileActivity).currentAccount;
                                kj4.H(i4);
                                Drawable[] drawableArr = PhotoViewer.i9;
                                File L2 = kj4.L(D2.f, PhotoViewer.n0(D2), true, true);
                                if (D2.p == 2) {
                                    z2 = true;
                                }
                                if (z2) {
                                    qy5 G = profileActivity.r0.G(realPosition2);
                                    i5 = ((e) profileActivity).currentAccount;
                                    kj4.H(i5);
                                    if (G == null) {
                                        tL_fileLocationToBeDeprecated = null;
                                    } else {
                                        tL_fileLocationToBeDeprecated = G.f;
                                    }
                                    str = kj4.L(tL_fileLocationToBeDeprecated, PhotoViewer.n0(G), true, true).getAbsolutePath();
                                } else {
                                    str = null;
                                }
                                profileActivity.u0.p(L2.getAbsolutePath(), str, z2);
                                return;
                            }
                            return;
                        } else if (i == 35) {
                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                            e69 e69Var4 = profileActivity.r0;
                            qy5 D3 = e69Var4.D(e69Var4.getRealPosition());
                            if (D3 != null) {
                                byte b = D3.p;
                                ee eeVar4 = alertDialog$Builder4.a;
                                if (b == 2) {
                                    r6 = 0;
                                    eeVar4.V = on6.M0(2131754068, null);
                                    eeVar4.X = on6.M0(2131754070, null);
                                } else {
                                    r6 = 0;
                                    eeVar4.V = on6.M0(2131754079, null);
                                    eeVar4.X = on6.M0(2131754081, null);
                                }
                                alertDialog$Builder4.j(on6.M0(2131751557, r6), new wd(this) {
                                    public final z69 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void p(defpackage.ee r13, int r14) {
                                        throw new UnsupportedOperationException("Method not decompiled: defpackage.x69.p(ee, int):void");
                                    }
                                });
                                alertDialog$Builder4.g(on6.M0(2131752564, r6), r6);
                                profileActivity.showDialog(eeVar4);
                                TextView textView4 = (TextView) eeVar4.d(-1);
                                if (textView4 != null) {
                                    m7c.X(textView4, j6c.k7, profileActivity.D0);
                                    return;
                                }
                                return;
                            }
                            return;
                        } else if (i == 36) {
                            profileActivity.q3();
                            return;
                        } else {
                            return;
                        }
                    } else {
                        i2 = 16;
                    }
                    if (i == i2) {
                        z2 = true;
                    }
                    profileActivity.k3(z2);
                }
            }
        }
    }
}
