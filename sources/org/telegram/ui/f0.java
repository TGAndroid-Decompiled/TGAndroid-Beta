package org.telegram.ui;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class f0 extends gf9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.e.K0;
    }

    @Override
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        ThemeActivity themeActivity = this.e;
        if (i != themeActivity.b0 && i != themeActivity.L && i != themeActivity.c0 && i != themeActivity.Z && i != themeActivity.Q && i != themeActivity.R && i != themeActivity.N && i != themeActivity.M) {
            if (i != themeActivity.g0 && i != themeActivity.a0 && i != themeActivity.v0 && i != themeActivity.B0 && i != themeActivity.H0) {
                if (i != themeActivity.s0 && i != themeActivity.W && i != themeActivity.d0 && i != themeActivity.P && i != themeActivity.i0 && i != themeActivity.o0 && i != themeActivity.l0 && i != themeActivity.K && i != themeActivity.J0 && i != themeActivity.z0 && i != themeActivity.C0 && i != themeActivity.D0 && i != themeActivity.E0) {
                    if (i != themeActivity.S && i != themeActivity.T && i != themeActivity.U && i != themeActivity.V) {
                        if (i != themeActivity.X && i != themeActivity.e0 && i != themeActivity.h0 && i != themeActivity.y && i != themeActivity.j0 && i != themeActivity.x && i != themeActivity.m0 && i != themeActivity.k0 && i != themeActivity.t0 && i != themeActivity.w0 && i != themeActivity.I0 && i != themeActivity.F0 && i != themeActivity.G0) {
                            if (i == themeActivity.f0) {
                                return 6;
                            }
                            if (i != themeActivity.Y && i != themeActivity.H && i != themeActivity.F) {
                                i2 = themeActivity.raiseToListenRow;
                                if (i != i2) {
                                    i3 = themeActivity.pauseOnRecordRow;
                                    if (i != i3 && i != themeActivity.E) {
                                        i4 = themeActivity.pauseOnMediaRow;
                                        if (i != i4 && i != themeActivity.G) {
                                            i5 = themeActivity.sensitiveContentRow;
                                            if (i != i5) {
                                                i6 = themeActivity.textSizeRow;
                                                if (i == i6) {
                                                    return 8;
                                                }
                                                if (i != themeActivity.n0) {
                                                    i7 = themeActivity.nightThemeRow;
                                                    if (i != i7) {
                                                        i8 = themeActivity.browserRow;
                                                        if (i != i8) {
                                                            if (i == themeActivity.p0) {
                                                                return 11;
                                                            }
                                                            if (i != themeActivity.r0) {
                                                                i9 = themeActivity.bubbleRadiusRow;
                                                                if (i != i9) {
                                                                    i10 = themeActivity.backgroundRow;
                                                                    if (i != i10 && i != themeActivity.y0) {
                                                                        i11 = themeActivity.createNewThemeRow;
                                                                        if (i != i11) {
                                                                            i12 = themeActivity.liteModeRow;
                                                                            if (i != i12) {
                                                                                i13 = themeActivity.stickersRow;
                                                                                if (i != i13 && i != themeActivity.A0) {
                                                                                    if (i == themeActivity.u0) {
                                                                                        return 15;
                                                                                    }
                                                                                    if (i == themeActivity.x0) {
                                                                                        return 16;
                                                                                    }
                                                                                    if (i == themeActivity.q0) {
                                                                                        return 17;
                                                                                    }
                                                                                    if (i != themeActivity.I && i != themeActivity.J) {
                                                                                        i14 = themeActivity.appIconSelectorRow;
                                                                                        if (i != i14) {
                                                                                            i15 = themeActivity.changeUserColor;
                                                                                            if (i == i15) {
                                                                                                return 21;
                                                                                            }
                                                                                            return 1;
                                                                                        }
                                                                                        return 20;
                                                                                    }
                                                                                    return 19;
                                                                                }
                                                                                return 14;
                                                                            }
                                                                            return 14;
                                                                        }
                                                                        return 14;
                                                                    }
                                                                    return 14;
                                                                }
                                                                return 13;
                                                            }
                                                            return 12;
                                                        }
                                                        return 10;
                                                    }
                                                    return 10;
                                                }
                                                return 9;
                                            }
                                            return 7;
                                        }
                                        return 7;
                                    }
                                    return 7;
                                }
                                return 7;
                            }
                            return 7;
                        }
                        return 5;
                    }
                    return 4;
                }
                return 3;
            }
            return 2;
        }
        return 1;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        int i2;
        int i3;
        String M0;
        String M02;
        boolean z;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        String M03;
        String M04;
        int i15 = ig9Var.f;
        View view = ig9Var.a;
        ThemeActivity themeActivity = this.e;
        boolean z2 = false;
        boolean z3 = true;
        if (i15 != 1) {
            if (i15 != 2) {
                if (i15 != 4) {
                    if (i15 != 5) {
                        if (i15 != 6) {
                            if (i15 != 7) {
                                if (i15 != 14) {
                                    if (i15 != 17) {
                                        if (i15 != 19) {
                                            if (i15 != 21) {
                                                switch (i15) {
                                                    case 10:
                                                        ow7 ow7Var = (ow7) view;
                                                        i13 = themeActivity.nightThemeRow;
                                                        if (i != i13) {
                                                            i14 = themeActivity.browserRow;
                                                            if (i == i14) {
                                                                ow7Var.b(kh6.M0(2131748947, null), kh6.M0(2131748946, null), 2131232039, themeActivity.getMessagesController().S2(), 0, false, true, false);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        if (nwb.o != 0) {
                                                            z2 = true;
                                                        }
                                                        if (z2) {
                                                            M03 = nwb.B0();
                                                        } else {
                                                            M03 = kh6.M0(2131753768, "AutoNightThemeOff");
                                                        }
                                                        if (z2) {
                                                            int i16 = nwb.o;
                                                            if (i16 == 1) {
                                                                M04 = kh6.M0(2131753772, "AutoNightScheduled");
                                                            } else if (i16 == 3) {
                                                                M04 = kh6.M0(2131753771, "AutoNightSystemDefault");
                                                            } else {
                                                                M04 = kh6.M0(2131753781, "AutoNightAdaptive");
                                                            }
                                                            M03 = bh4.y(M04, " ", M03);
                                                        }
                                                        ow7Var.b(kh6.M0(2131753769, "AutoNightTheme"), M03, 2131231851, z2, 0, false, true, false);
                                                        return;
                                                    case 11:
                                                        if (this.d) {
                                                            themeActivity.c.H1(themeActivity.b.getMeasuredWidth());
                                                            this.d = false;
                                                            return;
                                                        }
                                                        return;
                                                    case 12:
                                                        hf9 hf9Var = (hf9) view;
                                                        g0 g0Var = (g0) hf9Var.getAdapter();
                                                        g0Var.f();
                                                        int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                                                        if (indexOf == -1) {
                                                            indexOf = g0Var.b() - 1;
                                                        }
                                                        if (indexOf != -1) {
                                                            ((ra6) hf9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - bm.M(42.0f));
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        return;
                                                }
                                            }
                                            ((eb8) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        oa9 oa9Var = (oa9) view;
                                        if (i == themeActivity.I) {
                                            oa9Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            oa9Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((kf3) view).a();
                                    return;
                                }
                                gtb gtbVar = (gtb) view;
                                gtbVar.w = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    gtbVar.setSubtitle(null);
                                    int i17 = nwb.q6;
                                    gtbVar.g(i17, i17);
                                    String M05 = kh6.M0(2131752524, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    gtbVar.o(2131232076, M05, z2);
                                    return;
                                } else if (i != themeActivity.y0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                gtbVar.g(nwb.J5, nwb.G6);
                                                gtbVar.o(2131232048, kh6.M0(2131744447, null), true);
                                                gtbVar.setSubtitle(kh6.M0(2131744446, null));
                                                gtbVar.s = 64;
                                                gtbVar.w = (byte) 60;
                                                gtbVar.x = 20;
                                                return;
                                            } else if (i == themeActivity.A0) {
                                                gtbVar.g(nwb.J5, nwb.G6);
                                                gtbVar.o(2131232047, kh6.M0(2131744894, null), false);
                                                gtbVar.setSubtitle(kh6.M0(2131744920, null));
                                                gtbVar.s = 64;
                                                gtbVar.w = (byte) 60;
                                                gtbVar.x = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        gtbVar.g(nwb.J5, nwb.G6);
                                        gtbVar.o(2131232024, kh6.M0(2131748601, null), true);
                                        gtbVar.setSubtitle(kh6.M0(2131748600, null));
                                        gtbVar.w = (byte) 60;
                                        gtbVar.s = 64;
                                        gtbVar.x = 20;
                                        return;
                                    }
                                    gtbVar.setSubtitle(null);
                                    int i18 = nwb.q6;
                                    gtbVar.g(i18, i18);
                                    gtbVar.o(2131232107, kh6.M0(2131751670, null), false);
                                    return;
                                } else {
                                    gtbVar.setSubtitle(null);
                                    int i19 = nwb.q6;
                                    gtbVar.g(i19, i19);
                                    gtbVar.o(2131232410, kh6.M0(2131751239, null), true);
                                    return;
                                }
                            }
                            ktb ktbVar = (ktb) view;
                            if (i == themeActivity.Y) {
                                ktbVar.f(kh6.M0(2131753776, "AutoNightLocation"), nwb.p, true);
                                return;
                            } else if (i == themeActivity.O) {
                                ktbVar.f(kh6.M0(2131751115, "EnableAnimations"), xi7.e1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.H) {
                                ktbVar.f(kh6.M0(2131745296, "SendByEnter"), xi7.e1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.F) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    ktbVar.g(kh6.M0(2131746093, "RaiseToListen"), kh6.M0(2131746092, "RaiseToListenInfo"), bna.o0, true, true);
                                    return;
                                } else if (i != themeActivity.G) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            ktbVar.f(kh6.M0(2131747098, null), bna.B0, true);
                                            return;
                                        } else if (i != themeActivity.E) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                ktbVar.g(kh6.M0(2131744994, null), kh6.M0(2131744993, null), themeActivity.getMessagesController().h5(), true, true);
                                                return;
                                            }
                                            return;
                                        } else {
                                            ktbVar.g(kh6.M0(2131751396, "DirectShare"), kh6.M0(2131751395, "DirectShareInfo"), bna.t0, false, true);
                                            return;
                                        }
                                    }
                                    ktbVar.g(kh6.M0(2131747097, null), kh6.M0(2131747096, "PauseMusicOnRecordInfo"), bna.A0, true, true);
                                    return;
                                } else {
                                    ktbVar.g(kh6.M0(2131747919, "NextMediaTap"), kh6.M0(2131747918, "NextMediaTapInfo"), bna.p0, true, true);
                                    return;
                                }
                            } else {
                                ktbVar.g(kh6.M0(2131746091, "RaiseToSpeak"), kh6.M0(2131746090, "RaiseToSpeakInfo"), bna.n0, true, true);
                                return;
                            }
                        }
                        ((l01) view).setProgress(nwb.q);
                        return;
                    }
                    zk5 zk5Var = (zk5) view;
                    if (i == themeActivity.X) {
                        zk5Var.setText(kh6.M0(2131753773, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.e0) {
                        zk5Var.setText(kh6.M0(2131753780, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.h0) {
                        zk5Var.setText(kh6.M0(2131753774, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        zk5Var.setText(kh6.M0(2131745647, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.j0) {
                        if (themeActivity.f == 3) {
                            zk5Var.setText(kh6.M0(2131752813, "BuildMyOwnTheme"));
                            return;
                        } else {
                            zk5Var.setText(kh6.M0(2131751969, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        zk5Var.setText(kh6.M0(2131743777, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.m0) {
                        zk5Var.setText(kh6.M0(2131752183, "ChatList"));
                        return;
                    } else if (i == themeActivity.k0) {
                        zk5Var.setText(kh6.M0(2131752814, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.t0) {
                        zk5Var.setText(kh6.M0(2131752180, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.w0) {
                        zk5Var.setText(kh6.M0(2131745315, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.I0) {
                        zk5Var.setText(kh6.M0(2131754225, null));
                        return;
                    } else if (i == themeActivity.G0) {
                        zk5Var.setText(kh6.M0(2131747431, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.F0) {
                        zk5Var.setText(kh6.M0(2131748395, "MediaAndSoundSettings"));
                        return;
                    } else {
                        return;
                    }
                }
                pzb pzbVar = (pzb) view;
                if (i == themeActivity.S) {
                    String M06 = kh6.M0(2131753778, "AutoNightDisabled");
                    if (nwb.o == 0) {
                        z2 = true;
                    }
                    pzbVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.T) {
                    String M07 = kh6.M0(2131753772, "AutoNightScheduled");
                    if (nwb.o == 1) {
                        z2 = true;
                    }
                    pzbVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.U) {
                    String M08 = kh6.M0(2131753781, "AutoNightAdaptive");
                    if (nwb.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.V != -1) {
                        z2 = true;
                    }
                    pzbVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.V) {
                    String M09 = kh6.M0(2131753771, "AutoNightSystemDefault");
                    if (nwb.o != 3) {
                        z3 = false;
                    }
                    pzbVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            wtb wtbVar = (wtb) view;
            wtbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                wtbVar.setText(kh6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (nwb.q * 100.0f))));
                return;
            } else if (i == themeActivity.a0) {
                wtbVar.setText(ThemeActivity.x0());
                return;
            } else if (i == themeActivity.v0) {
                wtbVar.setText(kh6.M0(2131752179, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.H0) {
                wtbVar.setText(kh6.M0(2131748600, "LiteModeInfo"));
                return;
            } else {
                wtbVar.setFixedSize(12);
                wtbVar.setText("");
                return;
            }
        }
        evb evbVar = (evb) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (nwb.o != 0 && nwb.J != null) {
                evbVar.c(kh6.M0(2131753769, null), nwb.B0(), false, false);
            } else {
                evbVar.c(kh6.M0(2131753769, null), kh6.M0(2131753768, null), false, false);
            }
        } else if (i == themeActivity.b0) {
            int i20 = nwb.r;
            int i21 = i20 / 60;
            evbVar.c(kh6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i21), Integer.valueOf(i20 - (i21 * 60))), false, true);
        } else if (i == themeActivity.c0) {
            int i22 = nwb.s;
            int i23 = i22 / 60;
            evbVar.c(kh6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i23), Integer.valueOf(i22 - (i23 * 60))), false, false);
        } else if (i == themeActivity.Z) {
            evbVar.c(kh6.M0(2131753766, "AutoNightUpdateLocation"), nwb.w, false, false);
        } else if (i == themeActivity.R) {
            int i24 = xi7.e1().getInt("sortContactsBy", 0);
            if (i24 == 0) {
                M02 = kh6.M0(2131751558, "Default");
            } else if (i24 == 1) {
                M02 = kh6.M0(2131744951, "FirstName");
            } else {
                M02 = kh6.M0(2131744950, "LastName");
            }
            evbVar.c(kh6.M0(2131744955, "SortBy"), M02, false, true);
        } else if (i == themeActivity.Q) {
            evbVar.b(kh6.M0(2131749002, "ImportContacts"), true);
        } else if (i == themeActivity.L) {
            int i25 = bna.n1;
            if (i25 == 0) {
                M0 = kh6.M0(2131751324, "DistanceUnitsAutomatic");
            } else if (i25 == 1) {
                M0 = kh6.M0(2131751323, "DistanceUnitsKilometers");
            } else {
                M0 = kh6.M0(2131751322, "DistanceUnitsMiles");
            }
            String M010 = kh6.M0(2131751325, "DistanceUnits");
            boolean z4 = themeActivity.P0;
            if (themeActivity.E0 < 0) {
                z3 = false;
            }
            evbVar.c(M010, M0, z4, z3);
            themeActivity.P0 = false;
        } else if (i == themeActivity.M) {
            evbVar.c(kh6.M0(2131745463, null), z3a.a().a, themeActivity.Q0, false);
        } else if (i == themeActivity.N) {
            String M011 = kh6.M0(2131748174, null);
            if (bna.q0) {
                i3 = 2131748172;
            } else {
                i3 = 2131748173;
            }
            evbVar.c(M011, kh6.M0(i3, null), themeActivity.O0, false);
            themeActivity.O0 = false;
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        dxb dxbVar;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        jq5 jq5Var;
        int i7;
        int i8;
        int i9 = 3;
        float f2 = 21.0f;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                dxbVar = new evb(context);
                break;
            case 2:
                dxbVar = new wtb(context);
                break;
            case 3:
                dxbVar = new ska(context, (op9) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                lxb.X(textView, nwb.G6, null);
                js8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (kh6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = kh6.a0;
                if (z3) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                int i10 = i3 | 48;
                if (z3) {
                    f = 71.0f;
                } else {
                    f = 21.0f;
                }
                if (!z3) {
                    f2 = 23.0f;
                }
                frameLayout.addView(textView, k1f.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                lxb.s(imageView, nwb.Bi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232789);
                if (!kh6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, k1f.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                dxbVar = frameLayout;
                break;
            case 5:
                dxbVar = new zk5(context);
                break;
            case 6:
                dxbVar = new axb(this, context);
                break;
            case 7:
                dxbVar = new ktb(context);
                break;
            case 8:
                dxbVar = new exb(themeActivity, context);
                break;
            case 9:
                frameLayout = new bxb(context, (byte) 0);
                frameLayout.b = new oc2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(bm.M(21.0f), bm.M(10.0f), bm.M(21.0f), 0);
                int i11 = 0;
                while (true) {
                    oc2[] oc2VarArr = (oc2[]) frameLayout.b;
                    if (i11 < oc2VarArr.length) {
                        if (i11 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        oc2 oc2Var = new oc2(context, (byte) 0);
                        oc2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        oc2Var.e = textPaint;
                        oc2Var.setWillNotDraw(false);
                        oc2Var.c = z;
                        if (z) {
                            i4 = 2131752181;
                        } else {
                            i4 = 2131752182;
                        }
                        oc2Var.setContentDescription(kh6.M0(i4, null));
                        textPaint.setTextSize(bm.M(13.0f));
                        nc2 nc2Var = new nc2(oc2Var, context);
                        oc2Var.d = nc2Var;
                        nc2Var.setSize(bm.M(20.0f));
                        oc2Var.addView(nc2Var, k1f.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = bna.k1;
                        if (!z ? !z4 : z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        nc2Var.a(z2, false);
                        oc2VarArr[i11] = oc2Var;
                        oc2 oc2Var2 = ((oc2[]) frameLayout.b)[i11];
                        if (i11 == 1) {
                            i5 = 10;
                        } else {
                            i5 = 0;
                        }
                        frameLayout.addView(oc2Var2, k1f.m(0.5f, -1, -1, i5, 0, 0));
                        ((oc2[]) frameLayout.b)[i11].setOnClickListener(new x6((byte) 3, frameLayout, z));
                        i11++;
                    } else {
                        dxbVar = frameLayout;
                        break;
                    }
                }
            case 10:
                dxbVar = new ow7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                cxb cxbVar = new cxb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = cxbVar;
                cxbVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new uf9(-1, bm.M(148.0f)));
                dxbVar = view;
                break;
            case 12:
                final dxb dxbVar2 = new dxb(context, null, (byte) 0);
                dxbVar2.setFocusable(false);
                dxbVar2.setItemAnimator(null);
                dxbVar2.setLayoutAnimation(null);
                dxbVar2.setPadding(bm.M(11.0f), 0, bm.M(11.0f), 0);
                dxbVar2.setClipToPadding(false);
                ra6 ra6Var = new ra6();
                ra6Var.i1(0);
                dxbVar2.setLayoutManager(ra6Var);
                final g0 g0Var = new g0(themeActivity, context);
                dxbVar2.setAdapter(g0Var);
                dxbVar2.setOnItemClickListener(new ve9() {
                    @Override
                    public final void d(int i12, View view2) {
                        mwb C0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            C0 = nwb.J;
                        } else {
                            C0 = nwb.C0();
                        }
                        mwb mwbVar = C0;
                        g0 g0Var2 = g0Var;
                        if (i12 == g0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new dzb(mwbVar, false, 1, false, z8));
                        } else {
                            lwb lwbVar = (lwb) g0Var2.e.get(i12);
                            int i13 = mwbVar.Z;
                            int i14 = lwbVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                nwb.K1(mwbVar, z7, i14, view2);
                                r14.q(mwbVar, lwbVar.a);
                                nwb.M1(themeActivity2);
                            } else {
                                if (i14 >= 100) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (b == 1) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                themeActivity2.presentFragment(new dzb(mwbVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = bm.M(52.0f);
                        int i15 = left - M;
                        dxb dxbVar3 = dxbVar2;
                        if (i15 < 0) {
                            dxbVar3.A0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > dxbVar3.getMeasuredWidth()) {
                                dxbVar3.A0(i16 - dxbVar3.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = dxbVar3.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = dxbVar3.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                dxbVar2.setOnItemLongClickListener((xe9) new v7a(this, g0Var, (byte) 11));
                dxbVar2.setLayoutParams(new uf9(-1, bm.M(62.0f)));
                dxbVar = dxbVar2;
                break;
            case 13:
                dxbVar = new ywb(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                dxbVar = new gtb(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                dxbVar = new yob(context, i6);
                break;
            case 16:
                jq5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View pb8Var = new pb8(context, jq5Var, 0);
                pb8Var.setImportantForAccessibility(4);
                dxbVar = pb8Var;
                break;
            case 17:
                View kf3Var = new kf3(context, themeActivity, themeActivity.f);
                kf3Var.setFocusable(false);
                kf3Var.setLayoutParams(new uf9(-1, -2));
                dxbVar = kf3Var;
                break;
            case 19:
                dxbVar = new oa9(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ?? hf9Var = new hf9(context, null);
                hf9Var.g3 = new ArrayList();
                hf9Var.i3 = i7;
                hf9Var.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
                hf9Var.setFocusable(false);
                hf9Var.setItemAnimator(null);
                hf9Var.setLayoutAnimation(null);
                ra6 ra6Var2 = new ra6(0, false);
                hf9Var.h3 = ra6Var2;
                hf9Var.setLayoutManager(ra6Var2);
                hf9Var.setAdapter(new is(hf9Var, (byte) 0));
                hf9Var.i(new js(hf9Var, (byte) 0));
                hf9Var.setOnItemClickListener(new hs((Object) hf9Var, themeActivity, context, (byte) 0));
                hf9Var.G1();
                dxbVar = hf9Var;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                dxbVar = new eb8(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new ig9(dxbVar);
    }

    @Override
    public final void y(ig9 ig9Var) {
        boolean z;
        if (ig9Var.f == 4) {
            pzb pzbVar = (pzb) ig9Var.a;
            if (ig9Var.b() == nwb.o) {
                z = true;
            } else {
                z = false;
            }
            pzbVar.setTypeChecked(z);
        }
    }
}
