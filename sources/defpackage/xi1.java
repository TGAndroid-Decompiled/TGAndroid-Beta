package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xi1 extends bh9 {
    public final kj1 c;

    public xi1(kj1 kj1Var) {
        this.c = kj1Var;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i != 5 && i != 6) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.c.V;
    }

    @Override
    public final int d(int i) {
        kj1 kj1Var = this.c;
        if (i == kj1Var.W) {
            return 0;
        }
        if (i == kj1Var.a0) {
            return 2;
        }
        if (i == kj1Var.d0) {
            return 1;
        }
        if (i == kj1Var.X) {
            return 3;
        }
        if (i == kj1Var.f0) {
            return 4;
        }
        if (i != kj1Var.Y && i != kj1Var.g0 && i != kj1Var.j0 && i != kj1Var.l0 && i != kj1Var.n0) {
            if (i != kj1Var.b0 && i != kj1Var.i0) {
                return 7;
            }
            return 5;
        }
        return 6;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        boolean z;
        int i6;
        kj1 kj1Var = this.c;
        long j = kj1Var.a;
        int i7 = ci9Var.f;
        View view = ci9Var.a;
        if (i7 != 1) {
            if (i7 != 3) {
                if (i7 != 4) {
                    if (i7 != 5) {
                        if (i7 != 6) {
                            if (i7 == 7) {
                                fje fjeVar = (fje) view;
                                fjeVar.setFixedSize(0);
                                if (i == kj1Var.e0) {
                                    fjeVar.setFixedSize(12);
                                    fjeVar.setText("");
                                    return;
                                } else if (i == kj1Var.Z) {
                                    fjeVar.setText(fj6.M0(2131752235, null));
                                    return;
                                } else if (i == kj1Var.c0) {
                                    fjeVar.setText(fj6.M0(kj1Var.Z0(), null));
                                    return;
                                } else if (i == kj1Var.h0) {
                                    fjeVar.setText(fj6.M0(kj1Var.W0(), null));
                                    return;
                                } else if (i == kj1Var.k0) {
                                    fjeVar.setText(fj6.M0(kj1Var.Q0(), null));
                                    return;
                                } else if (i == kj1Var.m0) {
                                    fjeVar.setText(fj6.M0(kj1Var.M0(), null));
                                    return;
                                } else if (i == kj1Var.o0) {
                                    fjeVar.setText(fj6.M0(kj1Var.X0(), null));
                                    return;
                                } else if (i == 0) {
                                    fjeVar.setText("");
                                    fjeVar.setFixedSize(12);
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        }
                        yi1 yi1Var = (yi1) view;
                        yi1Var.e = false;
                        bwa bwaVar = yi1Var.a;
                        yi1Var.setWillNotDraw(true);
                        if (i == kj1Var.Y) {
                            i6 = ((e) kj1Var).currentAccount;
                            yi1Var.a(i6, kj1Var.f, true);
                            bwaVar.l(fj6.M0(2131752234, null), false);
                            if (kj1Var.b < kj1Var.getMessagesController().r4.n2.f()) {
                                yi1Var.e(kj1Var.getMessagesController().r4.n2.f());
                            } else {
                                yi1Var.e(0);
                            }
                            yi1Var.c(kj1Var.n, false, false);
                            return;
                        } else if (i == kj1Var.g0) {
                            i5 = ((e) kj1Var).currentAccount;
                            yi1Var.a(i5, kj1Var.s, false);
                            bwaVar.l(fj6.M0(2131752248, null), false);
                            if (kj1Var.i0 >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            yi1Var.e = z;
                            yi1Var.setWillNotDraw(!z);
                            if (kj1Var.b < kj1Var.V0()) {
                                yi1Var.e(kj1Var.V0());
                            } else {
                                yi1Var.e(0);
                            }
                            yi1Var.c(kj1Var.x, false, false);
                            return;
                        } else if (i == kj1Var.j0) {
                            i4 = ((e) kj1Var).currentAccount;
                            yi1Var.a(i4, kj1Var.s, false);
                            bwaVar.l(fj6.M0(kj1Var.S0(), null), false);
                            if (kj1Var.b < kj1Var.R0()) {
                                yi1Var.e(kj1Var.R0());
                            } else {
                                yi1Var.e(0);
                            }
                            yi1Var.c(gj3.f(kj1Var.H), gj3.A(kj1Var.H), false);
                            return;
                        } else if (i == kj1Var.l0) {
                            i3 = ((e) kj1Var).currentAccount;
                            yi1Var.a(i3, kj1Var.s, false);
                            bwaVar.l(fj6.M0(kj1Var.N0(), null), false);
                            if (kj1Var.b < kj1Var.T0()) {
                                yi1Var.e(kj1Var.T0());
                            } else {
                                yi1Var.e(0);
                            }
                            dxb P0 = kj1Var.getMessagesController().P0(-j);
                            if (P0 != null && (stickerSet2 = P0.emojiset) != null) {
                                yi1Var.c(kj1Var.P0(stickerSet2), false, false);
                                return;
                            } else {
                                yi1Var.c(0L, false, false);
                                return;
                            }
                        } else if (i == kj1Var.n0) {
                            bwaVar.l(fj6.M0(kj1Var.Y0(), null), false);
                            yi1Var.e(0);
                            dxb P02 = kj1Var.getMessagesController().P0(-j);
                            if (P02 != null && (stickerSet = P02.stickerset) != null) {
                                yi1Var.d(kj1Var.O0(stickerSet));
                                return;
                            } else {
                                yi1Var.c(0L, false, false);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    pie pieVar = (pie) view;
                    if (i == kj1Var.i0) {
                        pieVar.k(fj6.M0(2131752253, null), false);
                        return;
                    }
                    pieVar.k(fj6.M0(kj1Var.b1(), null), false);
                    if (kj1Var.b < kj1Var.L0()) {
                        pieVar.j(kj1Var.L0());
                        return;
                    } else {
                        pieVar.j(0);
                        return;
                    }
                }
                ((ie8) view).a(kj1Var.s, false);
                return;
            }
            ((bj1) view).a(kj1Var.f, false);
            return;
        }
        dj1 dj1Var = (dj1) view;
        rd8 rd8Var = dj1Var.a;
        cj1 cj1Var = dj1Var.b;
        i2 = ((e) kj1Var).currentAccount;
        rd8Var.b(i2, kj1Var.s, false);
        cj1Var.b(kj1Var.s, false);
        cj1Var.d(kj1Var.x, false, false);
        cj1Var.setForum(kj1Var.d1());
        cj1Var.e(gj3.f(kj1Var.H), false, false);
        cj1Var.a(kj1Var.f);
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        ule uleVar;
        ule uleVar2;
        ule uleVar3;
        int i2;
        ule uleVar4;
        int i3;
        ule uleVar5;
        ij1 ij1Var;
        ule uleVar6;
        int i4;
        ule uleVar7;
        lr5 lr5Var;
        ule uleVar8;
        int i5;
        kj1 kj1Var = this.c;
        if (i == 0) {
            Activity parentActivity = kj1Var.getParentActivity();
            lr5Var = ((e) kj1Var).parentLayout;
            int U0 = kj1Var.U0();
            long j = kj1Var.a;
            uleVar8 = ((e) kj1Var).resourceProvider;
            toe toeVar = new toe(parentActivity, lr5Var, U0, j, uleVar8);
            toeVar.L = true;
            toeVar.setImportantForAccessibility(4);
            toeVar.y = kj1Var;
            Drawable drawable = kj1Var.L;
            i5 = ((e) kj1Var).currentAccount;
            Drawable e = tw8.e(drawable, i5, kj1Var.J, kj1Var.N);
            kj1Var.L = e;
            toeVar.setOverrideBackground(e);
            ij1Var = toeVar;
        } else if (i == 2) {
            Activity parentActivity2 = kj1Var.getParentActivity();
            i4 = ((e) kj1Var).currentAccount;
            uleVar7 = ((e) kj1Var).resourceProvider;
            ij1 ij1Var2 = new ij1(i4, uleVar7, parentActivity2);
            ij1Var2.setWithRemovedStub(true);
            String h = tg2.h(kj1Var.J);
            if (h == null && kj1Var.J == null && kj1Var.K != null) {
                h = "❌";
            }
            ij1Var2.a(h, false);
            ij1Var2.setGalleryWallpaper(kj1Var.K);
            ij1Var2.setOnEmoticonSelected(new ubf(this) {
                public final xi1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    xi1 xi1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            kj1 kj1Var2 = xi1Var.c;
                            if (str == null) {
                                kj1Var2.J = kj1Var2.K;
                            } else if (str.equals("❌")) {
                                kj1Var2.J = null;
                            } else {
                                ?? tLObject = new TLObject();
                                kj1Var2.J = tLObject;
                                tLObject.id = 0L;
                                tLObject.flags |= 4;
                                tLObject.settings = new TLObject();
                                kj1Var2.J.settings.emoticon = str;
                            }
                            kj1Var2.m1(true);
                            kj1Var2.p1(true);
                            return;
                        default:
                            kj1 kj1Var3 = xi1Var.c;
                            kj1Var3.s = ((Integer) obj).intValue();
                            if (kj1Var3.H instanceof TLRPC.TL_emojiStatusCollectible) {
                                kj1Var3.H = null;
                            }
                            kj1Var3.m1(true);
                            kj1Var3.q1();
                            kj1Var3.o1(true);
                            return;
                    }
                }
            });
            ij1Var = ij1Var2;
        } else if (i == 5) {
            ij1Var = new pie(kj1Var.getParentActivity(), kj1Var.getResourceProvider());
        } else if (i == 6) {
            Activity parentActivity3 = kj1Var.getParentActivity();
            uleVar6 = ((e) kj1Var).resourceProvider;
            ?? frameLayout = new FrameLayout(parentActivity3);
            frameLayout.e = false;
            frameLayout.d = uleVar6;
            bwa bwaVar = new bwa(parentActivity3);
            frameLayout.a = bwaVar;
            bwaVar.setTextSize(16);
            ane.W(bwaVar, yle.A6, uleVar6);
            frameLayout.addView(bwaVar, euh.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
            frameLayout.c = new an(nm.M(24.0f), 13, frameLayout, false);
            ij1Var = frameLayout;
        } else if (i == 3) {
            Activity parentActivity4 = kj1Var.getParentActivity();
            i3 = ((e) kj1Var).currentAccount;
            uleVar5 = ((e) kj1Var).resourceProvider;
            bj1 bj1Var = new bj1(i3, uleVar5, parentActivity4);
            bj1Var.b.setOnItemClickListener(new k0(this, bj1Var, (byte) 6));
            ij1Var = bj1Var;
        } else if (i == 4) {
            Activity parentActivity5 = kj1Var.getParentActivity();
            i2 = ((e) kj1Var).currentAccount;
            uleVar4 = ((e) kj1Var).resourceProvider;
            ie8 ie8Var = new ie8(0, i2, uleVar4, parentActivity5);
            ie8Var.setDivider(false);
            ie8Var.setOnColorClick(new ubf(this) {
                public final xi1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    xi1 xi1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            kj1 kj1Var2 = xi1Var.c;
                            if (str == null) {
                                kj1Var2.J = kj1Var2.K;
                            } else if (str.equals("❌")) {
                                kj1Var2.J = null;
                            } else {
                                ?? tLObject = new TLObject();
                                kj1Var2.J = tLObject;
                                tLObject.id = 0L;
                                tLObject.flags |= 4;
                                tLObject.settings = new TLObject();
                                kj1Var2.J.settings.emoticon = str;
                            }
                            kj1Var2.m1(true);
                            kj1Var2.p1(true);
                            return;
                        default:
                            kj1 kj1Var3 = xi1Var.c;
                            kj1Var3.s = ((Integer) obj).intValue();
                            if (kj1Var3.H instanceof TLRPC.TL_emojiStatusCollectible) {
                                kj1Var3.H = null;
                            }
                            kj1Var3.m1(true);
                            kj1Var3.q1();
                            kj1Var3.o1(true);
                            return;
                    }
                }
            });
            ij1Var = ie8Var;
        } else if (i == 1) {
            FrameLayout dj1Var = new dj1(kj1Var, kj1Var.getParentActivity());
            ij1Var = dj1Var;
            if (kj1Var.d) {
                dj1Var.setTag(-33024);
                ij1Var = dj1Var;
            }
        } else if (i == 8) {
            Activity parentActivity6 = kj1Var.getParentActivity();
            uleVar3 = ((e) kj1Var).resourceProvider;
            ij1Var = new bm5(parentActivity6, uleVar3);
        } else if (i == 9) {
            Activity parentActivity7 = kj1Var.getParentActivity();
            uleVar2 = ((e) kj1Var).resourceProvider;
            ij1Var = new td8(uleVar2, parentActivity7, false);
        } else if (i == 10) {
            Activity parentActivity8 = kj1Var.getParentActivity();
            uleVar = ((e) kj1Var).resourceProvider;
            lp4 lp4Var = new lp4(parentActivity8, uleVar);
            lp4Var.setIsSingleCell(true);
            lp4Var.setViewType(35);
            ij1Var = lp4Var;
        } else {
            ij1Var = new fje(kj1Var.getParentActivity());
        }
        return new ci9(ij1Var);
    }

    @Override
    public final void y(ci9 ci9Var) {
        View view = ci9Var.a;
        boolean z = view instanceof dj1;
        kj1 kj1Var = this.c;
        if (z) {
            cj1 cj1Var = ((dj1) view).b;
            TLRPC.EmojiStatus emojiStatus = kj1Var.H;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                cj1Var.c(ck7.a(emojiStatus), false);
                cj1Var.d(((TLRPC.TL_emojiStatusCollectible) kj1Var.H).pattern_document_id, true, false);
            } else {
                cj1Var.b(kj1Var.s, false);
                cj1Var.d(kj1Var.x, false, false);
            }
            cj1Var.e(gj3.f(kj1Var.H), gj3.A(kj1Var.H), false);
            cj1Var.setForum(kj1Var.d1());
            cj1Var.a(kj1Var.f);
        } else if (view instanceof toe) {
            ((toe) view).setOverrideBackground(kj1Var.L);
        } else {
            kj1.n1(view);
        }
    }
}
