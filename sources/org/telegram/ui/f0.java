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
public final class f0 extends lc9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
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
    public final void t(pd9 pd9Var, int i) {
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
        int i15 = pd9Var.f;
        View view = pd9Var.a;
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
                                                        qt7 qt7Var = (qt7) view;
                                                        i13 = themeActivity.nightThemeRow;
                                                        if (i != i13) {
                                                            i14 = themeActivity.browserRow;
                                                            if (i == i14) {
                                                                qt7Var.b(qf6.M0(2131748955, null), qf6.M0(2131748954, null), 2131232037, themeActivity.getMessagesController().S2(), 0, false, true, false);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        if (wtb.o != 0) {
                                                            z2 = true;
                                                        }
                                                        if (z2) {
                                                            M03 = wtb.A0();
                                                        } else {
                                                            M03 = qf6.M0(2131753768, "AutoNightThemeOff");
                                                        }
                                                        if (z2) {
                                                            int i16 = wtb.o;
                                                            if (i16 == 1) {
                                                                M04 = qf6.M0(2131753772, "AutoNightScheduled");
                                                            } else if (i16 == 3) {
                                                                M04 = qf6.M0(2131753771, "AutoNightSystemDefault");
                                                            } else {
                                                                M04 = qf6.M0(2131753781, "AutoNightAdaptive");
                                                            }
                                                            M03 = en4.x(M04, " ", M03);
                                                        }
                                                        qt7Var.b(qf6.M0(2131753769, "AutoNightTheme"), M03, 2131231850, z2, 0, false, true, false);
                                                        return;
                                                    case 11:
                                                        if (this.d) {
                                                            themeActivity.c.H1(themeActivity.b.getMeasuredWidth());
                                                            this.d = false;
                                                            return;
                                                        }
                                                        return;
                                                    case 12:
                                                        mc9 mc9Var = (mc9) view;
                                                        g0 g0Var = (g0) mc9Var.getAdapter();
                                                        g0Var.f();
                                                        int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                                                        if (indexOf == -1) {
                                                            indexOf = g0Var.b() - 1;
                                                        }
                                                        if (indexOf != -1) {
                                                            ((w86) mc9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - pl.M(42.0f));
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        return;
                                                }
                                            }
                                            ((k88) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        r79 r79Var = (r79) view;
                                        if (i == themeActivity.I) {
                                            r79Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            r79Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((af3) view).a();
                                    return;
                                }
                                qqb qqbVar = (qqb) view;
                                qqbVar.w = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    qqbVar.setSubtitle(null);
                                    int i17 = wtb.q6;
                                    qqbVar.g(i17, i17);
                                    String M05 = qf6.M0(2131752523, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    qqbVar.o(2131232074, M05, z2);
                                    return;
                                } else if (i != themeActivity.z0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                qqbVar.g(wtb.J5, wtb.G6);
                                                qqbVar.o(2131232046, qf6.M0(2131744498, null), true);
                                                qqbVar.setSubtitle(qf6.M0(2131744497, null));
                                                qqbVar.s = 64;
                                                qqbVar.w = (byte) 60;
                                                qqbVar.x = 20;
                                                return;
                                            } else if (i == themeActivity.B0) {
                                                qqbVar.g(wtb.J5, wtb.G6);
                                                qqbVar.o(2131232045, qf6.M0(2131744943, null), false);
                                                qqbVar.setSubtitle(qf6.M0(2131744969, null));
                                                qqbVar.s = 64;
                                                qqbVar.w = (byte) 60;
                                                qqbVar.x = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        qqbVar.g(wtb.J5, wtb.G6);
                                        qqbVar.o(2131232022, qf6.M0(2131748609, null), true);
                                        qqbVar.setSubtitle(qf6.M0(2131748608, null));
                                        qqbVar.w = (byte) 60;
                                        qqbVar.s = 64;
                                        qqbVar.x = 20;
                                        return;
                                    }
                                    qqbVar.setSubtitle(null);
                                    int i18 = wtb.q6;
                                    qqbVar.g(i18, i18);
                                    qqbVar.o(2131232105, qf6.M0(2131751669, null), false);
                                    return;
                                } else {
                                    qqbVar.setSubtitle(null);
                                    int i19 = wtb.q6;
                                    qqbVar.g(i19, i19);
                                    qqbVar.o(2131232408, qf6.M0(2131751238, null), true);
                                    return;
                                }
                            }
                            uqb uqbVar = (uqb) view;
                            if (i == themeActivity.Y) {
                                uqbVar.f(qf6.M0(2131753776, "AutoNightLocation"), wtb.p, true);
                                return;
                            } else if (i == themeActivity.O) {
                                uqbVar.f(qf6.M0(2131751114, "EnableAnimations"), ah7.e1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.H) {
                                uqbVar.f(qf6.M0(2131745345, "SendByEnter"), ah7.e1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.F) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    uqbVar.g(qf6.M0(2131746141, "RaiseToListen"), qf6.M0(2131746140, "RaiseToListenInfo"), mka.o0, true, true);
                                    return;
                                } else if (i != themeActivity.G) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            uqbVar.f(qf6.M0(2131747146, null), mka.B0, true);
                                            return;
                                        } else if (i != themeActivity.E) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                uqbVar.g(qf6.M0(2131745043, null), qf6.M0(2131745042, null), themeActivity.getMessagesController().h5(), true, true);
                                                return;
                                            } else if (i == themeActivity.t0) {
                                                uqbVar.f(qf6.M0(2131753660, "BlurInChat"), mka.f(), true);
                                                return;
                                            } else {
                                                return;
                                            }
                                        } else {
                                            uqbVar.g(qf6.M0(2131751395, "DirectShare"), qf6.M0(2131751394, "DirectShareInfo"), mka.t0, false, true);
                                            return;
                                        }
                                    }
                                    uqbVar.g(qf6.M0(2131747145, null), qf6.M0(2131747144, "PauseMusicOnRecordInfo"), mka.A0, true, true);
                                    return;
                                } else {
                                    uqbVar.g(qf6.M0(2131747967, "NextMediaTap"), qf6.M0(2131747966, "NextMediaTapInfo"), mka.p0, true, true);
                                    return;
                                }
                            } else {
                                uqbVar.g(qf6.M0(2131746139, "RaiseToSpeak"), qf6.M0(2131746138, "RaiseToSpeakInfo"), mka.n0, true, true);
                                return;
                            }
                        }
                        ((b01) view).setProgress(wtb.q);
                        return;
                    }
                    hj5 hj5Var = (hj5) view;
                    if (i == themeActivity.X) {
                        hj5Var.setText(qf6.M0(2131753773, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.e0) {
                        hj5Var.setText(qf6.M0(2131753780, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.h0) {
                        hj5Var.setText(qf6.M0(2131753774, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        hj5Var.setText(qf6.M0(2131745696, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.j0) {
                        if (themeActivity.f == 3) {
                            hj5Var.setText(qf6.M0(2131752812, "BuildMyOwnTheme"));
                            return;
                        } else {
                            hj5Var.setText(qf6.M0(2131751968, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        hj5Var.setText(qf6.M0(2131743828, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.m0) {
                        hj5Var.setText(qf6.M0(2131752182, "ChatList"));
                        return;
                    } else if (i == themeActivity.k0) {
                        hj5Var.setText(qf6.M0(2131752813, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.u0) {
                        hj5Var.setText(qf6.M0(2131752179, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.x0) {
                        hj5Var.setText(qf6.M0(2131745364, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.J0) {
                        hj5Var.setText(qf6.M0(2131754225, null));
                        return;
                    } else if (i == themeActivity.H0) {
                        hj5Var.setText(qf6.M0(2131747479, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.G0) {
                        hj5Var.setText(qf6.M0(2131748403, "MediaAndSoundSettings"));
                        return;
                    } else {
                        return;
                    }
                }
                xwb xwbVar = (xwb) view;
                if (i == themeActivity.S) {
                    String M06 = qf6.M0(2131753778, "AutoNightDisabled");
                    if (wtb.o == 0) {
                        z2 = true;
                    }
                    xwbVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.T) {
                    String M07 = qf6.M0(2131753772, "AutoNightScheduled");
                    if (wtb.o == 1) {
                        z2 = true;
                    }
                    xwbVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.U) {
                    String M08 = qf6.M0(2131753781, "AutoNightAdaptive");
                    if (wtb.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.V != -1) {
                        z2 = true;
                    }
                    xwbVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.V) {
                    String M09 = qf6.M0(2131753771, "AutoNightSystemDefault");
                    if (wtb.o != 3) {
                        z3 = false;
                    }
                    xwbVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            grb grbVar = (grb) view;
            grbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                grbVar.setText(qf6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (wtb.q * 100.0f))));
                return;
            } else if (i == themeActivity.a0) {
                grbVar.setText(ThemeActivity.x0());
                return;
            } else if (i == themeActivity.w0) {
                grbVar.setText(qf6.M0(2131752178, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.I0) {
                grbVar.setText(qf6.M0(2131748608, "LiteModeInfo"));
                return;
            } else {
                grbVar.setFixedSize(12);
                grbVar.setText("");
                return;
            }
        }
        osb osbVar = (osb) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (wtb.o != 0 && wtb.J != null) {
                osbVar.c(qf6.M0(2131753769, null), wtb.A0(), false, false);
            } else {
                osbVar.c(qf6.M0(2131753769, null), qf6.M0(2131753768, null), false, false);
            }
        } else if (i == themeActivity.b0) {
            int i20 = wtb.r;
            int i21 = i20 / 60;
            osbVar.c(qf6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i21), Integer.valueOf(i20 - (i21 * 60))), false, true);
        } else if (i == themeActivity.c0) {
            int i22 = wtb.s;
            int i23 = i22 / 60;
            osbVar.c(qf6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i23), Integer.valueOf(i22 - (i23 * 60))), false, false);
        } else if (i == themeActivity.Z) {
            osbVar.c(qf6.M0(2131753766, "AutoNightUpdateLocation"), wtb.w, false, false);
        } else if (i == themeActivity.R) {
            int i24 = ah7.e1().getInt("sortContactsBy", 0);
            if (i24 == 0) {
                M02 = qf6.M0(2131751557, "Default");
            } else if (i24 == 1) {
                M02 = qf6.M0(2131745000, "FirstName");
            } else {
                M02 = qf6.M0(2131744999, "LastName");
            }
            osbVar.c(qf6.M0(2131745004, "SortBy"), M02, false, true);
        } else if (i == themeActivity.Q) {
            osbVar.b(qf6.M0(2131749010, "ImportContacts"), true);
        } else if (i == themeActivity.L) {
            int i25 = mka.n1;
            if (i25 == 0) {
                M0 = qf6.M0(2131751323, "DistanceUnitsAutomatic");
            } else if (i25 == 1) {
                M0 = qf6.M0(2131751322, "DistanceUnitsKilometers");
            } else {
                M0 = qf6.M0(2131751321, "DistanceUnitsMiles");
            }
            String M010 = qf6.M0(2131751324, "DistanceUnits");
            boolean z4 = themeActivity.Q0;
            if (themeActivity.F0 < 0) {
                z3 = false;
            }
            osbVar.c(M010, M0, z4, z3);
            themeActivity.Q0 = false;
        } else if (i == themeActivity.M) {
            osbVar.c(qf6.M0(2131745512, null), m1a.a().a, themeActivity.R0, false);
        } else if (i == themeActivity.N) {
            String M011 = qf6.M0(2131748182, null);
            if (mka.q0) {
                i3 = 2131748180;
            } else {
                i3 = 2131748181;
            }
            osbVar.c(M011, qf6.M0(i3, null), themeActivity.P0, false);
            themeActivity.P0 = false;
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        mub mubVar;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        so5 so5Var;
        int i7;
        int i8;
        int i9 = 3;
        float f2 = 21.0f;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                mubVar = new osb(context);
                break;
            case 2:
                mubVar = new grb(context);
                break;
            case 3:
                mubVar = new fia(context, (ep9) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                uub.X(textView, wtb.G6, null);
                op8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (qf6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = qf6.a0;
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
                frameLayout.addView(textView, sye.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                uub.s(imageView, wtb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232782);
                if (!qf6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, sye.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                mubVar = frameLayout;
                break;
            case 5:
                mubVar = new hj5(context);
                break;
            case 6:
                mubVar = new jub(this, context);
                break;
            case 7:
                mubVar = new uqb(context);
                break;
            case 8:
                mubVar = new nub(themeActivity, context);
                break;
            case 9:
                frameLayout = new kub(context, (byte) 0);
                frameLayout.b = new fc2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(pl.M(21.0f), pl.M(10.0f), pl.M(21.0f), 0);
                int i11 = 0;
                while (true) {
                    fc2[] fc2VarArr = (fc2[]) frameLayout.b;
                    if (i11 < fc2VarArr.length) {
                        if (i11 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        fc2 fc2Var = new fc2(context, (byte) 0);
                        fc2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        fc2Var.e = textPaint;
                        fc2Var.setWillNotDraw(false);
                        fc2Var.c = z;
                        if (z) {
                            i4 = 2131752180;
                        } else {
                            i4 = 2131752181;
                        }
                        fc2Var.setContentDescription(qf6.M0(i4, null));
                        textPaint.setTextSize(pl.M(13.0f));
                        ec2 ec2Var = new ec2(fc2Var, context);
                        fc2Var.d = ec2Var;
                        ec2Var.setSize(pl.M(20.0f));
                        fc2Var.addView(ec2Var, sye.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = mka.k1;
                        if (!z ? !z4 : z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ec2Var.a(z2, false);
                        fc2VarArr[i11] = fc2Var;
                        fc2 fc2Var2 = ((fc2[]) frameLayout.b)[i11];
                        if (i11 == 1) {
                            i5 = 10;
                        } else {
                            i5 = 0;
                        }
                        frameLayout.addView(fc2Var2, sye.m(0.5f, -1, -1, i5, 0, 0));
                        ((fc2[]) frameLayout.b)[i11].setOnClickListener(new v6((byte) 3, frameLayout, z));
                        i11++;
                    } else {
                        mubVar = frameLayout;
                        break;
                    }
                }
            case 10:
                mubVar = new qt7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                lub lubVar = new lub(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = lubVar;
                lubVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new bd9(-1, pl.M(148.0f)));
                mubVar = view;
                break;
            case 12:
                final mub mubVar2 = new mub(context, null, (byte) 0);
                mubVar2.setFocusable(false);
                mubVar2.setItemAnimator(null);
                mubVar2.setLayoutAnimation(null);
                mubVar2.setPadding(pl.M(11.0f), 0, pl.M(11.0f), 0);
                mubVar2.setClipToPadding(false);
                w86 w86Var = new w86();
                w86Var.i1(0);
                mubVar2.setLayoutManager(w86Var);
                final g0 g0Var = new g0(themeActivity, context);
                mubVar2.setAdapter(g0Var);
                mubVar2.setOnItemClickListener(new ac9() {
                    @Override
                    public final void c(int i12, View view2) {
                        vtb B0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            B0 = wtb.J;
                        } else {
                            B0 = wtb.B0();
                        }
                        vtb vtbVar = B0;
                        g0 g0Var2 = g0Var;
                        if (i12 == g0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new mwb(vtbVar, false, 1, false, z8));
                        } else {
                            utb utbVar = (utb) g0Var2.e.get(i12);
                            int i13 = vtbVar.Z;
                            int i14 = utbVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                wtb.I1(vtbVar, z7, i14, view2);
                                i14.q(vtbVar, utbVar.a);
                                wtb.K1(themeActivity2);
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
                                themeActivity2.presentFragment(new mwb(vtbVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = pl.M(52.0f);
                        int i15 = left - M;
                        mub mubVar3 = mubVar2;
                        if (i15 < 0) {
                            mubVar3.A0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > mubVar3.getMeasuredWidth()) {
                                mubVar3.A0(i16 - mubVar3.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = mubVar3.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = mubVar3.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                mubVar2.setOnItemLongClickListener((cc9) new k2a(this, g0Var, (byte) 11));
                mubVar2.setLayoutParams(new bd9(-1, pl.M(62.0f)));
                mubVar = mubVar2;
                break;
            case 13:
                mubVar = new hub(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                mubVar = new qqb(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                mubVar = new hmb(context, i6);
                break;
            case 16:
                so5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View v88Var = new v88(context, so5Var, 0);
                v88Var.setImportantForAccessibility(4);
                mubVar = v88Var;
                break;
            case 17:
                View af3Var = new af3(context, themeActivity, themeActivity.f);
                af3Var.setFocusable(false);
                af3Var.setLayoutParams(new bd9(-1, -2));
                mubVar = af3Var;
                break;
            case 19:
                mubVar = new r79(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ?? mc9Var = new mc9(context, null);
                mc9Var.f3 = new ArrayList();
                mc9Var.h3 = i7;
                mc9Var.setPadding(0, pl.M(12.0f), 0, pl.M(12.0f));
                mc9Var.setFocusable(false);
                mc9Var.setItemAnimator(null);
                mc9Var.setLayoutAnimation(null);
                w86 w86Var2 = new w86(0, false);
                mc9Var.g3 = w86Var2;
                mc9Var.setLayoutManager(w86Var2);
                mc9Var.setAdapter(new wr(mc9Var, (byte) 0));
                mc9Var.i(new xr(mc9Var, (byte) 0));
                mc9Var.setOnItemClickListener(new vr((Object) mc9Var, themeActivity, context, (byte) 0));
                mc9Var.G1();
                mubVar = mc9Var;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                mubVar = new k88(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new pd9(mubVar);
    }

    @Override
    public final void y(pd9 pd9Var) {
        boolean z;
        if (pd9Var.f == 4) {
            xwb xwbVar = (xwb) pd9Var.a;
            if (pd9Var.b() == wtb.o) {
                z = true;
            } else {
                z = false;
            }
            xwbVar.setTypeChecked(z);
        }
    }
}
