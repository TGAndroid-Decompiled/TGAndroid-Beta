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
public final class c0 extends jf9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public c0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        if (i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.e.R0;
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
        if (i != themeActivity.e0 && i != themeActivity.O && i != themeActivity.f0 && i != themeActivity.c0 && i != themeActivity.T && i != themeActivity.U && i != themeActivity.Q && i != themeActivity.P) {
            if (i != themeActivity.j0 && i != themeActivity.d0 && i != themeActivity.C0 && i != themeActivity.I0 && i != themeActivity.O0) {
                if (i != themeActivity.z0 && i != themeActivity.Z && i != themeActivity.g0 && i != themeActivity.S && i != themeActivity.l0 && i != themeActivity.v0 && i != themeActivity.s0 && i != themeActivity.N && i != themeActivity.Q0 && i != themeActivity.G0 && i != themeActivity.J0 && i != themeActivity.K0 && i != themeActivity.L0) {
                    if (i != themeActivity.V && i != themeActivity.W && i != themeActivity.X && i != themeActivity.Y) {
                        if (i != themeActivity.a0 && i != themeActivity.h0 && i != themeActivity.k0 && i != themeActivity.y && i != themeActivity.q0 && i != themeActivity.x && i != themeActivity.t0 && i != themeActivity.r0 && i != themeActivity.A0 && i != themeActivity.D0 && i != themeActivity.P0 && i != themeActivity.M0 && i != themeActivity.N0 && i != themeActivity.m0) {
                            if (i == themeActivity.i0) {
                                return 6;
                            }
                            if (i != themeActivity.b0 && i != themeActivity.K && i != themeActivity.I) {
                                i2 = themeActivity.raiseToListenRow;
                                if (i != i2) {
                                    i3 = themeActivity.pauseOnRecordRow;
                                    if (i != i3 && i != themeActivity.H) {
                                        i4 = themeActivity.pauseOnMediaRow;
                                        if (i != i4 && i != themeActivity.J) {
                                            i5 = themeActivity.sensitiveContentRow;
                                            if (i != i5) {
                                                i6 = themeActivity.textSizeRow;
                                                if (i == i6) {
                                                    return 8;
                                                }
                                                if (i != themeActivity.u0) {
                                                    i7 = themeActivity.nightThemeRow;
                                                    if (i != i7) {
                                                        i8 = themeActivity.browserRow;
                                                        if (i != i8) {
                                                            if (i == themeActivity.w0) {
                                                                return 11;
                                                            }
                                                            if (i != themeActivity.y0) {
                                                                i9 = themeActivity.bubbleRadiusRow;
                                                                if (i != i9) {
                                                                    i10 = themeActivity.backgroundRow;
                                                                    if (i != i10 && i != themeActivity.F0) {
                                                                        i11 = themeActivity.createNewThemeRow;
                                                                        if (i != i11) {
                                                                            i12 = themeActivity.liteModeRow;
                                                                            if (i != i12) {
                                                                                i13 = themeActivity.stickersRow;
                                                                                if (i != i13 && i != themeActivity.H0) {
                                                                                    if (i == themeActivity.B0) {
                                                                                        return 15;
                                                                                    }
                                                                                    if (i == themeActivity.E0) {
                                                                                        return 16;
                                                                                    }
                                                                                    if (i == themeActivity.x0) {
                                                                                        return 17;
                                                                                    }
                                                                                    if (i != themeActivity.L && i != themeActivity.M) {
                                                                                        i14 = themeActivity.appIconSelectorRow;
                                                                                        if (i != i14) {
                                                                                            i15 = themeActivity.changeUserColor;
                                                                                            if (i == i15) {
                                                                                                return 21;
                                                                                            }
                                                                                            if (i == themeActivity.n0) {
                                                                                                return 22;
                                                                                            }
                                                                                            if (i == themeActivity.o0) {
                                                                                                return 23;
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
    public final void t(kg9 kg9Var, int i) {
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
        int i15;
        String M03;
        String M04;
        int i16 = kg9Var.f;
        View view = kg9Var.a;
        ThemeActivity themeActivity = this.e;
        boolean z2 = false;
        boolean z3 = true;
        if (i16 != 1) {
            if (i16 != 2) {
                if (i16 != 4) {
                    if (i16 != 5) {
                        if (i16 != 6) {
                            if (i16 != 7) {
                                if (i16 != 14) {
                                    if (i16 != 17) {
                                        if (i16 != 19) {
                                            if (i16 != 21) {
                                                if (i16 != 23) {
                                                    switch (i16) {
                                                        case 10:
                                                            kx7 kx7Var = (kx7) view;
                                                            i14 = themeActivity.nightThemeRow;
                                                            if (i != i14) {
                                                                i15 = themeActivity.browserRow;
                                                                if (i == i15) {
                                                                    kx7Var.b(ki6.M0(2131748851, null), ki6.M0(2131748850, null), 2131232044, themeActivity.getMessagesController().W2(), 0, false, true, false);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            if (aje.o != 0) {
                                                                z2 = true;
                                                            }
                                                            if (z2) {
                                                                M03 = aje.A0();
                                                            } else {
                                                                M03 = ki6.M0(2131753737, "AutoNightThemeOff");
                                                            }
                                                            if (z2) {
                                                                int i17 = aje.o;
                                                                if (i17 == 1) {
                                                                    M04 = ki6.M0(2131753741, "AutoNightScheduled");
                                                                } else if (i17 == 3) {
                                                                    M04 = ki6.M0(2131753740, "AutoNightSystemDefault");
                                                                } else {
                                                                    M04 = ki6.M0(2131753750, "AutoNightAdaptive");
                                                                }
                                                                M03 = ss6.o(M04, " ", M03);
                                                            }
                                                            kx7Var.b(ki6.M0(2131753738, "AutoNightTheme"), M03, 2131231856, z2, 0, false, true, false);
                                                            return;
                                                        case 11:
                                                            if (this.d) {
                                                                themeActivity.c.J1(themeActivity.b.getMeasuredWidth());
                                                                this.d = false;
                                                                return;
                                                            }
                                                            return;
                                                        case 12:
                                                            kf9 kf9Var = (kf9) view;
                                                            d0 d0Var = (d0) kf9Var.getAdapter();
                                                            d0Var.f();
                                                            int indexOf = d0Var.e.indexOf(d0Var.d.i(false));
                                                            if (indexOf == -1) {
                                                                indexOf = d0Var.b() - 1;
                                                            }
                                                            if (indexOf != -1) {
                                                                ((tb6) kf9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - nm.M(42.0f));
                                                                return;
                                                            }
                                                            return;
                                                        default:
                                                            return;
                                                    }
                                                }
                                                rje rjeVar = (rje) view;
                                                if (themeActivity.p0 == 1) {
                                                    i13 = 2131748106;
                                                } else {
                                                    i13 = 2131748108;
                                                }
                                                rjeVar.d(ki6.M0(i13, null), false);
                                                return;
                                            }
                                            ((wb8) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        va9 va9Var = (va9) view;
                                        if (i == themeActivity.L) {
                                            va9Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            va9Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((uf3) view).a();
                                    return;
                                }
                                tfe tfeVar = (tfe) view;
                                tfeVar.x = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    tfeVar.setSubtitle(null);
                                    int i18 = aje.k6;
                                    tfeVar.g(i18, i18);
                                    String M05 = ki6.M0(2131752493, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    tfeVar.o(2131232081, M05, z2);
                                    return;
                                } else if (i != themeActivity.F0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                tfeVar.g(aje.D5, aje.A6);
                                                tfeVar.o(2131232053, ki6.M0(2131744310, null), true);
                                                tfeVar.setSubtitle(ki6.M0(2131744309, null));
                                                tfeVar.s = 64;
                                                tfeVar.x = (byte) 60;
                                                tfeVar.y = 20;
                                                return;
                                            } else if (i == themeActivity.H0) {
                                                tfeVar.g(aje.D5, aje.A6);
                                                tfeVar.o(2131232052, ki6.M0(2131744757, null), false);
                                                tfeVar.setSubtitle(ki6.M0(2131744783, null));
                                                tfeVar.s = 64;
                                                tfeVar.x = (byte) 60;
                                                tfeVar.y = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        tfeVar.g(aje.D5, aje.A6);
                                        tfeVar.o(2131232029, ki6.M0(2131748505, null), true);
                                        tfeVar.setSubtitle(ki6.M0(2131748504, null));
                                        tfeVar.x = (byte) 60;
                                        tfeVar.s = 64;
                                        tfeVar.y = 20;
                                        return;
                                    }
                                    tfeVar.setSubtitle(null);
                                    int i19 = aje.k6;
                                    tfeVar.g(i19, i19);
                                    tfeVar.o(2131232112, ki6.M0(2131751635, null), false);
                                    return;
                                } else {
                                    tfeVar.setSubtitle(null);
                                    int i20 = aje.k6;
                                    tfeVar.g(i20, i20);
                                    tfeVar.o(2131232415, ki6.M0(2131751204, null), true);
                                    return;
                                }
                            }
                            xfe xfeVar = (xfe) view;
                            if (i == themeActivity.b0) {
                                xfeVar.f(ki6.M0(2131753745, "AutoNightLocation"), aje.p, true);
                                return;
                            } else if (i == themeActivity.R) {
                                xfeVar.f(ki6.M0(2131751080, "EnableAnimations"), gj7.g1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.K) {
                                xfeVar.f(ki6.M0(2131745188, "SendByEnter"), gj7.g1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.I) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    xfeVar.g(ki6.M0(2131745991, "RaiseToListen"), ki6.M0(2131745990, "RaiseToListenInfo"), fna.n0, true, true);
                                    return;
                                } else if (i != themeActivity.J) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            xfeVar.f(ki6.M0(2131746997, null), fna.A0, true);
                                            return;
                                        } else if (i != themeActivity.H) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                xfeVar.g(ki6.M0(2131744886, null), ki6.M0(2131744885, null), themeActivity.getMessagesController().n5(), true, true);
                                                return;
                                            }
                                            return;
                                        } else {
                                            xfeVar.g(ki6.M0(2131751361, "DirectShare"), ki6.M0(2131751360, "DirectShareInfo"), fna.s0, false, true);
                                            return;
                                        }
                                    }
                                    xfeVar.g(ki6.M0(2131746996, null), ki6.M0(2131746995, "PauseMusicOnRecordInfo"), fna.z0, true, true);
                                    return;
                                } else {
                                    xfeVar.g(ki6.M0(2131747818, "NextMediaTap"), ki6.M0(2131747817, "NextMediaTapInfo"), fna.o0, true, true);
                                    return;
                                }
                            } else {
                                xfeVar.g(ki6.M0(2131745989, "RaiseToSpeak"), ki6.M0(2131745988, "RaiseToSpeakInfo"), fna.m0, true, true);
                                return;
                            }
                        }
                        ((t01) view).setProgress(aje.q);
                        return;
                    }
                    zl5 zl5Var = (zl5) view;
                    if (i == themeActivity.a0) {
                        zl5Var.setText(ki6.M0(2131753742, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.h0) {
                        zl5Var.setText(ki6.M0(2131753749, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.k0) {
                        zl5Var.setText(ki6.M0(2131753743, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        zl5Var.setText(ki6.M0(2131745545, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.q0) {
                        if (themeActivity.f == 3) {
                            zl5Var.setText(ki6.M0(2131752782, "BuildMyOwnTheme"));
                            return;
                        } else {
                            zl5Var.setText(ki6.M0(2131751934, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        zl5Var.setText(ki6.M0(2131743640, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.t0) {
                        zl5Var.setText(ki6.M0(2131752149, "ChatList"));
                        return;
                    } else if (i == themeActivity.r0) {
                        zl5Var.setText(ki6.M0(2131752783, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.A0) {
                        zl5Var.setText(ki6.M0(2131752146, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.D0) {
                        zl5Var.setText(ki6.M0(2131745207, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.P0) {
                        zl5Var.setText(ki6.M0(2131754193, null));
                        return;
                    } else if (i == themeActivity.N0) {
                        zl5Var.setText(ki6.M0(2131747330, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.M0) {
                        zl5Var.setText(ki6.M0(2131748299, "MediaAndSoundSettings"));
                        return;
                    } else if (i == themeActivity.m0) {
                        zl5Var.setText(ki6.M0(2131748110, null));
                        return;
                    } else {
                        return;
                    }
                }
                cme cmeVar = (cme) view;
                if (i == themeActivity.V) {
                    String M06 = ki6.M0(2131753747, "AutoNightDisabled");
                    if (aje.o == 0) {
                        z2 = true;
                    }
                    cmeVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.W) {
                    String M07 = ki6.M0(2131753741, "AutoNightScheduled");
                    if (aje.o == 1) {
                        z2 = true;
                    }
                    cmeVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.X) {
                    String M08 = ki6.M0(2131753750, "AutoNightAdaptive");
                    if (aje.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.Y != -1) {
                        z2 = true;
                    }
                    cmeVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.Y) {
                    String M09 = ki6.M0(2131753740, "AutoNightSystemDefault");
                    if (aje.o != 3) {
                        z3 = false;
                    }
                    cmeVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            jge jgeVar = (jge) view;
            jgeVar.setFixedSize(0);
            if (i == themeActivity.j0) {
                jgeVar.setText(ki6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (aje.q * 100.0f))));
                return;
            } else if (i == themeActivity.d0) {
                jgeVar.setText(ThemeActivity.F0());
                return;
            } else if (i == themeActivity.C0) {
                jgeVar.setText(ki6.M0(2131752145, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.O0) {
                jgeVar.setText(ki6.M0(2131748504, "LiteModeInfo"));
                return;
            } else {
                jgeVar.setFixedSize(12);
                jgeVar.setText("");
                return;
            }
        }
        rhe rheVar = (rhe) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (aje.o != 0 && aje.J != null) {
                rheVar.c(ki6.M0(2131753738, null), aje.A0(), false, false);
            } else {
                rheVar.c(ki6.M0(2131753738, null), ki6.M0(2131753737, null), false, false);
            }
        } else if (i == themeActivity.e0) {
            int i21 = aje.r;
            int i22 = i21 / 60;
            rheVar.c(ki6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i22), Integer.valueOf(i21 - (i22 * 60))), false, true);
        } else if (i == themeActivity.f0) {
            int i23 = aje.s;
            int i24 = i23 / 60;
            rheVar.c(ki6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i24), Integer.valueOf(i23 - (i24 * 60))), false, false);
        } else if (i == themeActivity.c0) {
            rheVar.c(ki6.M0(2131753735, "AutoNightUpdateLocation"), aje.w, false, false);
        } else if (i == themeActivity.U) {
            int i25 = gj7.g1().getInt("sortContactsBy", 0);
            if (i25 == 0) {
                M02 = ki6.M0(2131751523, "Default");
            } else if (i25 == 1) {
                M02 = ki6.M0(2131744814, "FirstName");
            } else {
                M02 = ki6.M0(2131744813, "LastName");
            }
            rheVar.c(ki6.M0(2131744818, "SortBy"), M02, false, true);
        } else if (i == themeActivity.T) {
            rheVar.b(ki6.M0(2131748906, "ImportContacts"), true);
        } else if (i == themeActivity.O) {
            int i26 = fna.o1;
            if (i26 == 0) {
                M0 = ki6.M0(2131751289, "DistanceUnitsAutomatic");
            } else if (i26 == 1) {
                M0 = ki6.M0(2131751288, "DistanceUnitsKilometers");
            } else {
                M0 = ki6.M0(2131751287, "DistanceUnitsMiles");
            }
            String M010 = ki6.M0(2131751290, "DistanceUnits");
            boolean z4 = themeActivity.W0;
            if (themeActivity.L0 < 0) {
                z3 = false;
            }
            rheVar.c(M010, M0, z4, z3);
            themeActivity.W0 = false;
        } else if (i == themeActivity.P) {
            rheVar.c(ki6.M0(2131745361, null), f4a.a().a, themeActivity.X0, false);
        } else if (i == themeActivity.Q) {
            String M011 = ki6.M0(2131748073, null);
            if (fna.p0) {
                i3 = 2131748071;
            } else {
                i3 = 2131748072;
            }
            rheVar.c(M011, ki6.M0(i3, null), themeActivity.V0, false);
            themeActivity.V0 = false;
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        float f2;
        fd7 fd7Var;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        jr5 jr5Var;
        int i7;
        int i8;
        int i9 = 3;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                fd7Var = new rhe(context);
                break;
            case 2:
                fd7Var = new jge(context);
                break;
            case 3:
                fd7Var = new yka(context, (g59) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                cke.X(textView, aje.A6, null);
                vs8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (ki6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = ki6.a0;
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
                if (z3) {
                    f2 = 21.0f;
                } else {
                    f2 = 23.0f;
                }
                frameLayout.addView(textView, nqh.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                cke.s(imageView, aje.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232794);
                if (!ki6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, nqh.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                fd7Var = frameLayout;
                break;
            case 5:
                fd7Var = new zl5(context);
                break;
            case 6:
                fd7Var = new nje(this, context);
                break;
            case 7:
                fd7Var = new xfe(context);
                break;
            case 8:
                fd7Var = new vje(themeActivity, context);
                break;
            case 9:
                frameLayout = new oje(context, (byte) 0);
                frameLayout.b = new fc2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(nm.M(21.0f), nm.M(10.0f), nm.M(21.0f), 0);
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
                            i4 = 2131752147;
                        } else {
                            i4 = 2131752148;
                        }
                        fc2Var.setContentDescription(ki6.M0(i4, null));
                        textPaint.setTextSize(nm.M(13.0f));
                        ec2 ec2Var = new ec2(fc2Var, context);
                        fc2Var.d = ec2Var;
                        ec2Var.setSize(nm.M(20.0f));
                        fc2Var.addView(ec2Var, nqh.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = fna.l1;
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
                        frameLayout.addView(fc2Var2, nqh.m(0.5f, -1, -1, i5, 0, 0));
                        ((fc2[]) frameLayout.b)[i11].setOnClickListener(new w6(frameLayout, z, (byte) 3));
                        i11++;
                    } else {
                        fd7Var = frameLayout;
                        break;
                    }
                }
            case 10:
                fd7Var = new kx7(21, 60, null, this.c, true);
                break;
            case 11:
                this.d = true;
                pje pjeVar = new pje(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = pjeVar;
                pjeVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new wf9(-1, nm.M(148.0f)));
                fd7Var = view;
                break;
            case 12:
                final qje qjeVar = new qje(context, null, (byte) 0);
                qjeVar.setFocusable(false);
                qjeVar.setItemAnimator(null);
                qjeVar.setLayoutAnimation(null);
                qjeVar.setPadding(nm.M(11.0f), 0, nm.M(11.0f), 0);
                qjeVar.setClipToPadding(false);
                tb6 tb6Var = new tb6();
                tb6Var.i1(0);
                qjeVar.setLayoutManager(tb6Var);
                final d0 d0Var = new d0(themeActivity, context);
                qjeVar.setAdapter(d0Var);
                qjeVar.setOnItemClickListener(new ye9() {
                    @Override
                    public final void f(int i12, View view2) {
                        zie B0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = c0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            B0 = aje.J;
                        } else {
                            B0 = aje.B0();
                        }
                        zie zieVar = B0;
                        d0 d0Var2 = d0Var;
                        if (i12 == d0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new ple(zieVar, false, 1, false, z8));
                        } else {
                            yie yieVar = (yie) d0Var2.e.get(i12);
                            int i13 = zieVar.c0;
                            int i14 = yieVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                aje.K1(zieVar, z7, i14, view2);
                                x24.r(zieVar, yieVar.a);
                                aje.M1(themeActivity2);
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
                                themeActivity2.presentFragment(new ple(zieVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = nm.M(52.0f);
                        int i15 = left - M;
                        qje qjeVar2 = qjeVar;
                        if (i15 < 0) {
                            qjeVar2.C0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > qjeVar2.getMeasuredWidth()) {
                                qjeVar2.C0(i16 - qjeVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = qjeVar2.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = qjeVar2.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                qjeVar.setOnItemLongClickListener((af9) new dx9(this, d0Var, (byte) 16));
                qjeVar.setLayoutParams(new wf9(-1, nm.M(62.0f)));
                fd7Var = qjeVar;
                break;
            case 13:
                fd7Var = new lje(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                fd7Var = new tfe(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                fd7Var = new qob(context, i6);
                break;
            case 16:
                jr5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View hc8Var = new hc8(context, jr5Var, 0);
                hc8Var.setImportantForAccessibility(4);
                fd7Var = hc8Var;
                break;
            case 17:
                View uf3Var = new uf3(context, themeActivity, themeActivity.f);
                uf3Var.setFocusable(false);
                uf3Var.setLayoutParams(new wf9(-1, -2));
                fd7Var = uf3Var;
                break;
            case 19:
                fd7Var = new va9(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ?? kf9Var = new kf9(context, null);
                kf9Var.i3 = new ArrayList();
                kf9Var.k3 = i7;
                kf9Var.setPadding(0, nm.M(12.0f), 0, nm.M(12.0f));
                kf9Var.setFocusable(false);
                kf9Var.setItemAnimator(null);
                kf9Var.setLayoutAnimation(null);
                tb6 tb6Var2 = new tb6(0, false);
                kf9Var.j3 = tb6Var2;
                kf9Var.setLayoutManager(tb6Var2);
                kf9Var.setAdapter(new vs(kf9Var, (byte) 0));
                kf9Var.i(new ws(kf9Var, (byte) 0));
                kf9Var.setOnItemClickListener(new us((Object) kf9Var, themeActivity, context, (byte) 0));
                kf9Var.I1();
                fd7Var = kf9Var;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                fd7Var = new wb8(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                fd7 fd7Var2 = new fd7(context);
                fd7Var2.setDelegate(new dx9(this, fd7Var2, (byte) 15));
                fd7Var = fd7Var2;
                break;
            case 23:
                ?? jgeVar = new jge(context);
                jgeVar.H = -1;
                jgeVar.I = 1.0f;
                fd7Var = jgeVar;
                break;
        }
        return new kg9(fd7Var);
    }

    @Override
    public final void y(kg9 kg9Var) {
        boolean z;
        if (kg9Var.f == 4) {
            cme cmeVar = (cme) kg9Var.a;
            if (kg9Var.b() == aje.o) {
                z = true;
            } else {
                z = false;
            }
            cmeVar.setTypeChecked(z);
        }
    }
}
