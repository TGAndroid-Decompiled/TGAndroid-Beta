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
public final class f0 extends sd9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        if (i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.e.L0;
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
            if (i != themeActivity.g0 && i != themeActivity.a0 && i != themeActivity.w0 && i != themeActivity.C0 && i != themeActivity.I0) {
                if (i != themeActivity.s0 && i != themeActivity.W && i != themeActivity.d0 && i != themeActivity.P && i != themeActivity.i0 && i != themeActivity.o0 && i != themeActivity.l0 && i != themeActivity.K && i != themeActivity.K0 && i != themeActivity.A0 && i != themeActivity.D0 && i != themeActivity.E0 && i != themeActivity.F0) {
                    if (i != themeActivity.S && i != themeActivity.T && i != themeActivity.U && i != themeActivity.V) {
                        if (i != themeActivity.X && i != themeActivity.e0 && i != themeActivity.h0 && i != themeActivity.y && i != themeActivity.j0 && i != themeActivity.x && i != themeActivity.m0 && i != themeActivity.k0 && i != themeActivity.u0 && i != themeActivity.x0 && i != themeActivity.J0 && i != themeActivity.G0 && i != themeActivity.H0) {
                            if (i == themeActivity.f0) {
                                return 6;
                            }
                            if (i != themeActivity.Y && i != themeActivity.H && i != themeActivity.F) {
                                i2 = themeActivity.raiseToListenRow;
                                if (i != i2) {
                                    i3 = themeActivity.pauseOnRecordRow;
                                    if (i != i3 && i != themeActivity.E && i != themeActivity.t0) {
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
                                                                    if (i != i10 && i != themeActivity.z0) {
                                                                        i11 = themeActivity.createNewThemeRow;
                                                                        if (i != i11) {
                                                                            i12 = themeActivity.liteModeRow;
                                                                            if (i != i12) {
                                                                                i13 = themeActivity.stickersRow;
                                                                                if (i != i13 && i != themeActivity.B0) {
                                                                                    if (i == themeActivity.v0) {
                                                                                        return 15;
                                                                                    }
                                                                                    if (i == themeActivity.y0) {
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
    public final void t(ue9 ue9Var, int i) {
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
        int i15 = ue9Var.f;
        View view = ue9Var.a;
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
                                                        cv7 cv7Var = (cv7) view;
                                                        i13 = themeActivity.nightThemeRow;
                                                        if (i != i13) {
                                                            i14 = themeActivity.browserRow;
                                                            if (i == i14) {
                                                                cv7Var.b(ag6.M0(2131748955, null), ag6.M0(2131748954, null), 2131232037, themeActivity.getMessagesController().S2(), 0, false, true, false);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        if (lvb.o != 0) {
                                                            z2 = true;
                                                        }
                                                        if (z2) {
                                                            M03 = lvb.A0();
                                                        } else {
                                                            M03 = ag6.M0(2131753768, "AutoNightThemeOff");
                                                        }
                                                        if (z2) {
                                                            int i16 = lvb.o;
                                                            if (i16 == 1) {
                                                                M04 = ag6.M0(2131753772, "AutoNightScheduled");
                                                            } else if (i16 == 3) {
                                                                M04 = ag6.M0(2131753771, "AutoNightSystemDefault");
                                                            } else {
                                                                M04 = ag6.M0(2131753781, "AutoNightAdaptive");
                                                            }
                                                            M03 = wx6.o(M04, " ", M03);
                                                        }
                                                        cv7Var.b(ag6.M0(2131753769, "AutoNightTheme"), M03, 2131231850, z2, 0, false, true, false);
                                                        return;
                                                    case 11:
                                                        if (this.d) {
                                                            themeActivity.c.G1(themeActivity.b.getMeasuredWidth());
                                                            this.d = false;
                                                            return;
                                                        }
                                                        return;
                                                    case 12:
                                                        td9 td9Var = (td9) view;
                                                        g0 g0Var = (g0) td9Var.getAdapter();
                                                        g0Var.f();
                                                        int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                                                        if (indexOf == -1) {
                                                            indexOf = g0Var.b() - 1;
                                                        }
                                                        if (indexOf != -1) {
                                                            ((g96) td9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - pl.M(42.0f));
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        return;
                                                }
                                            }
                                            ((s98) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        a99 a99Var = (a99) view;
                                        if (i == themeActivity.I) {
                                            a99Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            a99Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((ze3) view).a();
                                    return;
                                }
                                dsb dsbVar = (dsb) view;
                                dsbVar.w = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    dsbVar.setSubtitle(null);
                                    int i17 = lvb.q6;
                                    dsbVar.g(i17, i17);
                                    String M05 = ag6.M0(2131752523, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    dsbVar.o(2131232074, M05, z2);
                                    return;
                                } else if (i != themeActivity.z0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                dsbVar.g(lvb.J5, lvb.G6);
                                                dsbVar.o(2131232046, ag6.M0(2131744455, null), true);
                                                dsbVar.setSubtitle(ag6.M0(2131744454, null));
                                                dsbVar.s = 64;
                                                dsbVar.w = (byte) 60;
                                                dsbVar.x = 20;
                                                return;
                                            } else if (i == themeActivity.B0) {
                                                dsbVar.g(lvb.J5, lvb.G6);
                                                dsbVar.o(2131232045, ag6.M0(2131744902, null), false);
                                                dsbVar.setSubtitle(ag6.M0(2131744928, null));
                                                dsbVar.s = 64;
                                                dsbVar.w = (byte) 60;
                                                dsbVar.x = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        dsbVar.g(lvb.J5, lvb.G6);
                                        dsbVar.o(2131232022, ag6.M0(2131748609, null), true);
                                        dsbVar.setSubtitle(ag6.M0(2131748608, null));
                                        dsbVar.w = (byte) 60;
                                        dsbVar.s = 64;
                                        dsbVar.x = 20;
                                        return;
                                    }
                                    dsbVar.setSubtitle(null);
                                    int i18 = lvb.q6;
                                    dsbVar.g(i18, i18);
                                    dsbVar.o(2131232105, ag6.M0(2131751669, null), false);
                                    return;
                                } else {
                                    dsbVar.setSubtitle(null);
                                    int i19 = lvb.q6;
                                    dsbVar.g(i19, i19);
                                    dsbVar.o(2131232408, ag6.M0(2131751238, null), true);
                                    return;
                                }
                            }
                            hsb hsbVar = (hsb) view;
                            if (i == themeActivity.Y) {
                                hsbVar.f(ag6.M0(2131753776, "AutoNightLocation"), lvb.p, true);
                                return;
                            } else if (i == themeActivity.O) {
                                hsbVar.f(ag6.M0(2131751114, "EnableAnimations"), kh7.e1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.H) {
                                hsbVar.f(ag6.M0(2131745304, "SendByEnter"), kh7.e1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.F) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    hsbVar.g(ag6.M0(2131746101, "RaiseToListen"), ag6.M0(2131746100, "RaiseToListenInfo"), tla.o0, true, true);
                                    return;
                                } else if (i != themeActivity.G) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            hsbVar.f(ag6.M0(2131747106, null), tla.B0, true);
                                            return;
                                        } else if (i != themeActivity.E) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                hsbVar.g(ag6.M0(2131745002, null), ag6.M0(2131745001, null), themeActivity.getMessagesController().h5(), true, true);
                                                return;
                                            } else if (i == themeActivity.t0) {
                                                hsbVar.f(ag6.M0(2131753660, "BlurInChat"), tla.f(), true);
                                                return;
                                            } else {
                                                return;
                                            }
                                        } else {
                                            hsbVar.g(ag6.M0(2131751395, "DirectShare"), ag6.M0(2131751394, "DirectShareInfo"), tla.t0, false, true);
                                            return;
                                        }
                                    }
                                    hsbVar.g(ag6.M0(2131747105, null), ag6.M0(2131747104, "PauseMusicOnRecordInfo"), tla.A0, true, true);
                                    return;
                                } else {
                                    hsbVar.g(ag6.M0(2131747927, "NextMediaTap"), ag6.M0(2131747926, "NextMediaTapInfo"), tla.p0, true, true);
                                    return;
                                }
                            } else {
                                hsbVar.g(ag6.M0(2131746099, "RaiseToSpeak"), ag6.M0(2131746098, "RaiseToSpeakInfo"), tla.n0, true, true);
                                return;
                            }
                        }
                        ((b01) view).setProgress(lvb.q);
                        return;
                    }
                    pj5 pj5Var = (pj5) view;
                    if (i == themeActivity.X) {
                        pj5Var.setText(ag6.M0(2131753773, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.e0) {
                        pj5Var.setText(ag6.M0(2131753780, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.h0) {
                        pj5Var.setText(ag6.M0(2131753774, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        pj5Var.setText(ag6.M0(2131745655, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.j0) {
                        if (themeActivity.f == 3) {
                            pj5Var.setText(ag6.M0(2131752812, "BuildMyOwnTheme"));
                            return;
                        } else {
                            pj5Var.setText(ag6.M0(2131751968, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        pj5Var.setText(ag6.M0(2131743785, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.m0) {
                        pj5Var.setText(ag6.M0(2131752182, "ChatList"));
                        return;
                    } else if (i == themeActivity.k0) {
                        pj5Var.setText(ag6.M0(2131752813, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.u0) {
                        pj5Var.setText(ag6.M0(2131752179, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.x0) {
                        pj5Var.setText(ag6.M0(2131745323, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.J0) {
                        pj5Var.setText(ag6.M0(2131754225, null));
                        return;
                    } else if (i == themeActivity.H0) {
                        pj5Var.setText(ag6.M0(2131747439, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.G0) {
                        pj5Var.setText(ag6.M0(2131748403, "MediaAndSoundSettings"));
                        return;
                    } else {
                        return;
                    }
                }
                oyb oybVar = (oyb) view;
                if (i == themeActivity.S) {
                    String M06 = ag6.M0(2131753778, "AutoNightDisabled");
                    if (lvb.o == 0) {
                        z2 = true;
                    }
                    oybVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.T) {
                    String M07 = ag6.M0(2131753772, "AutoNightScheduled");
                    if (lvb.o == 1) {
                        z2 = true;
                    }
                    oybVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.U) {
                    String M08 = ag6.M0(2131753781, "AutoNightAdaptive");
                    if (lvb.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.V != -1) {
                        z2 = true;
                    }
                    oybVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.V) {
                    String M09 = ag6.M0(2131753771, "AutoNightSystemDefault");
                    if (lvb.o != 3) {
                        z3 = false;
                    }
                    oybVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            tsb tsbVar = (tsb) view;
            tsbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                tsbVar.setText(ag6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (lvb.q * 100.0f))));
                return;
            } else if (i == themeActivity.a0) {
                tsbVar.setText(ThemeActivity.x0());
                return;
            } else if (i == themeActivity.w0) {
                tsbVar.setText(ag6.M0(2131752178, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.I0) {
                tsbVar.setText(ag6.M0(2131748608, "LiteModeInfo"));
                return;
            } else {
                tsbVar.setFixedSize(12);
                tsbVar.setText("");
                return;
            }
        }
        bub bubVar = (bub) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (lvb.o != 0 && lvb.J != null) {
                bubVar.c(ag6.M0(2131753769, null), lvb.A0(), false, false);
            } else {
                bubVar.c(ag6.M0(2131753769, null), ag6.M0(2131753768, null), false, false);
            }
        } else if (i == themeActivity.b0) {
            int i20 = lvb.r;
            int i21 = i20 / 60;
            bubVar.c(ag6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i21), Integer.valueOf(i20 - (i21 * 60))), false, true);
        } else if (i == themeActivity.c0) {
            int i22 = lvb.s;
            int i23 = i22 / 60;
            bubVar.c(ag6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i23), Integer.valueOf(i22 - (i23 * 60))), false, false);
        } else if (i == themeActivity.Z) {
            bubVar.c(ag6.M0(2131753766, "AutoNightUpdateLocation"), lvb.w, false, false);
        } else if (i == themeActivity.R) {
            int i24 = kh7.e1().getInt("sortContactsBy", 0);
            if (i24 == 0) {
                M02 = ag6.M0(2131751557, "Default");
            } else if (i24 == 1) {
                M02 = ag6.M0(2131744959, "FirstName");
            } else {
                M02 = ag6.M0(2131744958, "LastName");
            }
            bubVar.c(ag6.M0(2131744963, "SortBy"), M02, false, true);
        } else if (i == themeActivity.Q) {
            bubVar.b(ag6.M0(2131749010, "ImportContacts"), true);
        } else if (i == themeActivity.L) {
            int i25 = tla.n1;
            if (i25 == 0) {
                M0 = ag6.M0(2131751323, "DistanceUnitsAutomatic");
            } else if (i25 == 1) {
                M0 = ag6.M0(2131751322, "DistanceUnitsKilometers");
            } else {
                M0 = ag6.M0(2131751321, "DistanceUnitsMiles");
            }
            String M010 = ag6.M0(2131751324, "DistanceUnits");
            boolean z4 = themeActivity.Q0;
            if (themeActivity.F0 < 0) {
                z3 = false;
            }
            bubVar.c(M010, M0, z4, z3);
            themeActivity.Q0 = false;
        } else if (i == themeActivity.M) {
            bubVar.c(ag6.M0(2131745471, null), s2a.a().a, themeActivity.R0, false);
        } else if (i == themeActivity.N) {
            String M011 = ag6.M0(2131748182, null);
            if (tla.q0) {
                i3 = 2131748180;
            } else {
                i3 = 2131748181;
            }
            bubVar.c(M011, ag6.M0(i3, null), themeActivity.P0, false);
            themeActivity.P0 = false;
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        bwb bwbVar;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        zo5 zo5Var;
        int i7;
        int i8;
        int i9 = 3;
        float f2 = 21.0f;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                bwbVar = new bub(context);
                break;
            case 2:
                bwbVar = new tsb(context);
                break;
            case 3:
                bwbVar = new mja(context, (io9) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                jwb.X(textView, lvb.G6, null);
                xq8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (ag6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = ag6.a0;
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
                frameLayout.addView(textView, j0f.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                jwb.s(imageView, lvb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232786);
                if (!ag6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, j0f.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                bwbVar = frameLayout;
                break;
            case 5:
                bwbVar = new pj5(context);
                break;
            case 6:
                bwbVar = new yvb(this, context);
                break;
            case 7:
                bwbVar = new hsb(context);
                break;
            case 8:
                bwbVar = new cwb(themeActivity, context);
                break;
            case 9:
                frameLayout = new zvb(context, (byte) 0);
                frameLayout.b = new ec2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(pl.M(21.0f), pl.M(10.0f), pl.M(21.0f), 0);
                int i11 = 0;
                while (true) {
                    ec2[] ec2VarArr = (ec2[]) frameLayout.b;
                    if (i11 < ec2VarArr.length) {
                        if (i11 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ec2 ec2Var = new ec2(context, (byte) 0);
                        ec2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        ec2Var.e = textPaint;
                        ec2Var.setWillNotDraw(false);
                        ec2Var.c = z;
                        if (z) {
                            i4 = 2131752180;
                        } else {
                            i4 = 2131752181;
                        }
                        ec2Var.setContentDescription(ag6.M0(i4, null));
                        textPaint.setTextSize(pl.M(13.0f));
                        dc2 dc2Var = new dc2(ec2Var, context);
                        ec2Var.d = dc2Var;
                        dc2Var.setSize(pl.M(20.0f));
                        ec2Var.addView(dc2Var, j0f.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = tla.k1;
                        if (!z ? !z4 : z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        dc2Var.a(z2, false);
                        ec2VarArr[i11] = ec2Var;
                        ec2 ec2Var2 = ((ec2[]) frameLayout.b)[i11];
                        if (i11 == 1) {
                            i5 = 10;
                        } else {
                            i5 = 0;
                        }
                        frameLayout.addView(ec2Var2, j0f.m(0.5f, -1, -1, i5, 0, 0));
                        ((ec2[]) frameLayout.b)[i11].setOnClickListener(new w6((byte) 3, frameLayout, z));
                        i11++;
                    } else {
                        bwbVar = frameLayout;
                        break;
                    }
                }
            case 10:
                bwbVar = new cv7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                awb awbVar = new awb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = awbVar;
                awbVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new ge9(-1, pl.M(148.0f)));
                bwbVar = view;
                break;
            case 12:
                final bwb bwbVar2 = new bwb(context, null, (byte) 0);
                bwbVar2.setFocusable(false);
                bwbVar2.setItemAnimator(null);
                bwbVar2.setLayoutAnimation(null);
                bwbVar2.setPadding(pl.M(11.0f), 0, pl.M(11.0f), 0);
                bwbVar2.setClipToPadding(false);
                g96 g96Var = new g96();
                g96Var.i1(0);
                bwbVar2.setLayoutManager(g96Var);
                final g0 g0Var = new g0(themeActivity, context);
                bwbVar2.setAdapter(g0Var);
                bwbVar2.setOnItemClickListener(new hd9() {
                    @Override
                    public final void c(int i12, View view2) {
                        kvb B0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            B0 = lvb.J;
                        } else {
                            B0 = lvb.B0();
                        }
                        kvb kvbVar = B0;
                        g0 g0Var2 = g0Var;
                        if (i12 == g0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new cyb(kvbVar, false, 1, false, z8));
                        } else {
                            jvb jvbVar = (jvb) g0Var2.e.get(i12);
                            int i13 = kvbVar.Z;
                            int i14 = jvbVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                lvb.I1(kvbVar, z7, i14, view2);
                                i14.q(kvbVar, jvbVar.a);
                                lvb.K1(themeActivity2);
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
                                themeActivity2.presentFragment(new cyb(kvbVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = pl.M(52.0f);
                        int i15 = left - M;
                        bwb bwbVar3 = bwbVar2;
                        if (i15 < 0) {
                            bwbVar3.A0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > bwbVar3.getMeasuredWidth()) {
                                bwbVar3.A0(i16 - bwbVar3.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = bwbVar3.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = bwbVar3.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                bwbVar2.setOnItemLongClickListener((jd9) new q3a(this, g0Var, (byte) 11));
                bwbVar2.setLayoutParams(new ge9(-1, pl.M(62.0f)));
                bwbVar = bwbVar2;
                break;
            case 13:
                bwbVar = new wvb(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                bwbVar = new dsb(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                bwbVar = new unb(context, i6);
                break;
            case 16:
                zo5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View da8Var = new da8(context, zo5Var, 0);
                da8Var.setImportantForAccessibility(4);
                bwbVar = da8Var;
                break;
            case 17:
                View ze3Var = new ze3(context, themeActivity, themeActivity.f);
                ze3Var.setFocusable(false);
                ze3Var.setLayoutParams(new ge9(-1, -2));
                bwbVar = ze3Var;
                break;
            case 19:
                bwbVar = new a99(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ?? td9Var = new td9(context, null);
                td9Var.f3 = new ArrayList();
                td9Var.h3 = i7;
                td9Var.setPadding(0, pl.M(12.0f), 0, pl.M(12.0f));
                td9Var.setFocusable(false);
                td9Var.setItemAnimator(null);
                td9Var.setLayoutAnimation(null);
                g96 g96Var2 = new g96(0, false);
                td9Var.g3 = g96Var2;
                td9Var.setLayoutManager(g96Var2);
                td9Var.setAdapter(new wr(td9Var, (byte) 0));
                td9Var.i(new xr(td9Var, (byte) 0));
                td9Var.setOnItemClickListener(new vr((Object) td9Var, themeActivity, context, (byte) 0));
                td9Var.F1();
                bwbVar = td9Var;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                bwbVar = new s98(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new ue9(bwbVar);
    }

    @Override
    public final void y(ue9 ue9Var) {
        boolean z;
        if (ue9Var.f == 4) {
            oyb oybVar = (oyb) ue9Var.a;
            if (ue9Var.b() == lvb.o) {
                z = true;
            } else {
                z = false;
            }
            oybVar.setTypeChecked(z);
        }
    }
}
