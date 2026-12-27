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
public final class f0 extends no9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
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
    public final void t(pp9 pp9Var, int i) {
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
        int i16 = pp9Var.f;
        View view = pp9Var.a;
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
                                                            p48 p48Var = (p48) view;
                                                            i14 = themeActivity.nightThemeRow;
                                                            if (i != i14) {
                                                                i15 = themeActivity.browserRow;
                                                                if (i == i15) {
                                                                    p48Var.b(qo6.M0(2131748851, null), qo6.M0(2131748850, null), 2131232044, themeActivity.getMessagesController().W2(), 0, false, true, false);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            if (ord.o != 0) {
                                                                z2 = true;
                                                            }
                                                            if (z2) {
                                                                M03 = ord.A0();
                                                            } else {
                                                                M03 = qo6.M0(2131753737, "AutoNightThemeOff");
                                                            }
                                                            if (z2) {
                                                                int i17 = ord.o;
                                                                if (i17 == 1) {
                                                                    M04 = qo6.M0(2131753741, "AutoNightScheduled");
                                                                } else if (i17 == 3) {
                                                                    M04 = qo6.M0(2131753740, "AutoNightSystemDefault");
                                                                } else {
                                                                    M04 = qo6.M0(2131753750, "AutoNightAdaptive");
                                                                }
                                                                M03 = qz6.n(M04, " ", M03);
                                                            }
                                                            p48Var.b(qo6.M0(2131753738, "AutoNightTheme"), M03, 2131231856, z2, 0, false, true, false);
                                                            return;
                                                        case 11:
                                                            if (this.d) {
                                                                themeActivity.c.J1(themeActivity.b.getMeasuredWidth());
                                                                this.d = false;
                                                                return;
                                                            }
                                                            return;
                                                        case 12:
                                                            oo9 oo9Var = (oo9) view;
                                                            g0 g0Var = (g0) oo9Var.getAdapter();
                                                            g0Var.f();
                                                            int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                                                            if (indexOf == -1) {
                                                                indexOf = g0Var.b() - 1;
                                                            }
                                                            if (indexOf != -1) {
                                                                ((xh6) oo9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - an.M(42.0f));
                                                                return;
                                                            }
                                                            return;
                                                        default:
                                                            return;
                                                    }
                                                }
                                                fsd fsdVar = (fsd) view;
                                                if (themeActivity.p0 == 1) {
                                                    i13 = 2131748106;
                                                } else {
                                                    i13 = 2131748108;
                                                }
                                                fsdVar.d(qo6.M0(i13, null), false);
                                                return;
                                            }
                                            ((ck8) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        wj9 wj9Var = (wj9) view;
                                        if (i == themeActivity.L) {
                                            wj9Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            wj9Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((pi3) view).a();
                                    return;
                                }
                                hod hodVar = (hod) view;
                                hodVar.x = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    hodVar.setSubtitle(null);
                                    int i18 = ord.k6;
                                    hodVar.g(i18, i18);
                                    String M05 = qo6.M0(2131752493, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    hodVar.o(2131232081, M05, z2);
                                    return;
                                } else if (i != themeActivity.F0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                hodVar.g(ord.D5, ord.A6);
                                                hodVar.o(2131232053, qo6.M0(2131744310, null), true);
                                                hodVar.setSubtitle(qo6.M0(2131744309, null));
                                                hodVar.s = 64;
                                                hodVar.x = (byte) 60;
                                                hodVar.y = 20;
                                                return;
                                            } else if (i == themeActivity.H0) {
                                                hodVar.g(ord.D5, ord.A6);
                                                hodVar.o(2131232052, qo6.M0(2131744757, null), false);
                                                hodVar.setSubtitle(qo6.M0(2131744783, null));
                                                hodVar.s = 64;
                                                hodVar.x = (byte) 60;
                                                hodVar.y = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        hodVar.g(ord.D5, ord.A6);
                                        hodVar.o(2131232029, qo6.M0(2131748505, null), true);
                                        hodVar.setSubtitle(qo6.M0(2131748504, null));
                                        hodVar.x = (byte) 60;
                                        hodVar.s = 64;
                                        hodVar.y = 20;
                                        return;
                                    }
                                    hodVar.setSubtitle(null);
                                    int i19 = ord.k6;
                                    hodVar.g(i19, i19);
                                    hodVar.o(2131232112, qo6.M0(2131751635, null), false);
                                    return;
                                } else {
                                    hodVar.setSubtitle(null);
                                    int i20 = ord.k6;
                                    hodVar.g(i20, i20);
                                    hodVar.o(2131232415, qo6.M0(2131751204, null), true);
                                    return;
                                }
                            }
                            lod lodVar = (lod) view;
                            if (i == themeActivity.b0) {
                                lodVar.f(qo6.M0(2131753745, "AutoNightLocation"), ord.p, true);
                                return;
                            } else if (i == themeActivity.R) {
                                lodVar.f(qo6.M0(2131751080, "EnableAnimations"), kq7.g1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.K) {
                                lodVar.f(qo6.M0(2131745188, "SendByEnter"), kq7.g1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.I) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    lodVar.g(qo6.M0(2131745991, "RaiseToListen"), qo6.M0(2131745990, "RaiseToListenInfo"), pxa.n0, true, true);
                                    return;
                                } else if (i != themeActivity.J) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            lodVar.f(qo6.M0(2131746997, null), pxa.A0, true);
                                            return;
                                        } else if (i != themeActivity.H) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                lodVar.g(qo6.M0(2131744886, null), qo6.M0(2131744885, null), themeActivity.getMessagesController().n5(), true, true);
                                                return;
                                            }
                                            return;
                                        } else {
                                            lodVar.g(qo6.M0(2131751361, "DirectShare"), qo6.M0(2131751360, "DirectShareInfo"), pxa.s0, false, true);
                                            return;
                                        }
                                    }
                                    lodVar.g(qo6.M0(2131746996, null), qo6.M0(2131746995, "PauseMusicOnRecordInfo"), pxa.z0, true, true);
                                    return;
                                } else {
                                    lodVar.g(qo6.M0(2131747818, "NextMediaTap"), qo6.M0(2131747817, "NextMediaTapInfo"), pxa.o0, true, true);
                                    return;
                                }
                            } else {
                                lodVar.g(qo6.M0(2131745989, "RaiseToSpeak"), qo6.M0(2131745988, "RaiseToSpeakInfo"), pxa.m0, true, true);
                                return;
                            }
                        }
                        ((v11) view).setProgress(ord.q);
                        return;
                    }
                    or5 or5Var = (or5) view;
                    if (i == themeActivity.a0) {
                        or5Var.setText(qo6.M0(2131753742, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.h0) {
                        or5Var.setText(qo6.M0(2131753749, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.k0) {
                        or5Var.setText(qo6.M0(2131753743, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        or5Var.setText(qo6.M0(2131745545, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.q0) {
                        if (themeActivity.f == 3) {
                            or5Var.setText(qo6.M0(2131752782, "BuildMyOwnTheme"));
                            return;
                        } else {
                            or5Var.setText(qo6.M0(2131751934, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        or5Var.setText(qo6.M0(2131743640, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.t0) {
                        or5Var.setText(qo6.M0(2131752149, "ChatList"));
                        return;
                    } else if (i == themeActivity.r0) {
                        or5Var.setText(qo6.M0(2131752783, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.A0) {
                        or5Var.setText(qo6.M0(2131752146, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.D0) {
                        or5Var.setText(qo6.M0(2131745207, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.P0) {
                        or5Var.setText(qo6.M0(2131754193, null));
                        return;
                    } else if (i == themeActivity.N0) {
                        or5Var.setText(qo6.M0(2131747330, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.M0) {
                        or5Var.setText(qo6.M0(2131748299, "MediaAndSoundSettings"));
                        return;
                    } else if (i == themeActivity.m0) {
                        or5Var.setText(qo6.M0(2131748110, null));
                        return;
                    } else {
                        return;
                    }
                }
                xud xudVar = (xud) view;
                if (i == themeActivity.V) {
                    String M06 = qo6.M0(2131753747, "AutoNightDisabled");
                    if (ord.o == 0) {
                        z2 = true;
                    }
                    xudVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.W) {
                    String M07 = qo6.M0(2131753741, "AutoNightScheduled");
                    if (ord.o == 1) {
                        z2 = true;
                    }
                    xudVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.X) {
                    String M08 = qo6.M0(2131753750, "AutoNightAdaptive");
                    if (ord.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.Y != -1) {
                        z2 = true;
                    }
                    xudVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.Y) {
                    String M09 = qo6.M0(2131753740, "AutoNightSystemDefault");
                    if (ord.o != 3) {
                        z3 = false;
                    }
                    xudVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            xod xodVar = (xod) view;
            xodVar.setFixedSize(0);
            if (i == themeActivity.j0) {
                xodVar.setText(qo6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (ord.q * 100.0f))));
                return;
            } else if (i == themeActivity.d0) {
                xodVar.setText(ThemeActivity.F0());
                return;
            } else if (i == themeActivity.C0) {
                xodVar.setText(qo6.M0(2131752145, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.O0) {
                xodVar.setText(qo6.M0(2131748504, "LiteModeInfo"));
                return;
            } else {
                xodVar.setFixedSize(12);
                xodVar.setText("");
                return;
            }
        }
        fqd fqdVar = (fqd) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (ord.o != 0 && ord.J != null) {
                fqdVar.c(qo6.M0(2131753738, null), ord.A0(), false, false);
            } else {
                fqdVar.c(qo6.M0(2131753738, null), qo6.M0(2131753737, null), false, false);
            }
        } else if (i == themeActivity.e0) {
            int i21 = ord.r;
            int i22 = i21 / 60;
            fqdVar.c(qo6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i22), Integer.valueOf(i21 - (i22 * 60))), false, true);
        } else if (i == themeActivity.f0) {
            int i23 = ord.s;
            int i24 = i23 / 60;
            fqdVar.c(qo6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i24), Integer.valueOf(i23 - (i24 * 60))), false, false);
        } else if (i == themeActivity.c0) {
            fqdVar.c(qo6.M0(2131753735, "AutoNightUpdateLocation"), ord.w, false, false);
        } else if (i == themeActivity.U) {
            int i25 = kq7.g1().getInt("sortContactsBy", 0);
            if (i25 == 0) {
                M02 = qo6.M0(2131751523, "Default");
            } else if (i25 == 1) {
                M02 = qo6.M0(2131744814, "FirstName");
            } else {
                M02 = qo6.M0(2131744813, "LastName");
            }
            fqdVar.c(qo6.M0(2131744818, "SortBy"), M02, false, true);
        } else if (i == themeActivity.T) {
            fqdVar.b(qo6.M0(2131748906, "ImportContacts"), true);
        } else if (i == themeActivity.O) {
            int i26 = pxa.o1;
            if (i26 == 0) {
                M0 = qo6.M0(2131751289, "DistanceUnitsAutomatic");
            } else if (i26 == 1) {
                M0 = qo6.M0(2131751288, "DistanceUnitsKilometers");
            } else {
                M0 = qo6.M0(2131751287, "DistanceUnitsMiles");
            }
            String M010 = qo6.M0(2131751290, "DistanceUnits");
            boolean z4 = themeActivity.W0;
            if (themeActivity.L0 < 0) {
                z3 = false;
            }
            fqdVar.c(M010, M0, z4, z3);
            themeActivity.W0 = false;
        } else if (i == themeActivity.P) {
            fqdVar.c(qo6.M0(2131745361, null), zda.a().a, themeActivity.X0, false);
        } else if (i == themeActivity.Q) {
            String M011 = qo6.M0(2131748073, null);
            if (pxa.p0) {
                i3 = 2131748071;
            } else {
                i3 = 2131748072;
            }
            fqdVar.c(M011, qo6.M0(i3, null), themeActivity.V0, false);
            themeActivity.V0 = false;
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        float f2;
        ik7 ik7Var;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        yw5 yw5Var;
        int i7;
        int i8;
        int i9 = 3;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                ik7Var = new fqd(context);
                break;
            case 2:
                ik7Var = new xod(context);
                break;
            case 3:
                ik7Var = new iva(context, (de9) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                qsd.X(textView, ord.A6, null);
                g19.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (qo6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = qo6.a0;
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
                frameLayout.addView(textView, tzg.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                qsd.s(imageView, ord.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232794);
                if (!qo6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, tzg.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                ik7Var = frameLayout;
                break;
            case 5:
                ik7Var = new or5(context);
                break;
            case 6:
                ik7Var = new bsd(this, context);
                break;
            case 7:
                ik7Var = new lod(context);
                break;
            case 8:
                ik7Var = new jsd(themeActivity, context);
                break;
            case 9:
                frameLayout = new csd(context, (byte) 0);
                frameLayout.b = new ne2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(an.M(21.0f), an.M(10.0f), an.M(21.0f), 0);
                int i11 = 0;
                while (true) {
                    ne2[] ne2VarArr = (ne2[]) frameLayout.b;
                    if (i11 < ne2VarArr.length) {
                        if (i11 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ne2 ne2Var = new ne2(context, (byte) 0);
                        ne2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        ne2Var.e = textPaint;
                        ne2Var.setWillNotDraw(false);
                        ne2Var.c = z;
                        if (z) {
                            i4 = 2131752147;
                        } else {
                            i4 = 2131752148;
                        }
                        ne2Var.setContentDescription(qo6.M0(i4, null));
                        textPaint.setTextSize(an.M(13.0f));
                        me2 me2Var = new me2(ne2Var, context);
                        ne2Var.d = me2Var;
                        me2Var.setSize(an.M(20.0f));
                        ne2Var.addView(me2Var, tzg.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = pxa.l1;
                        if (!z ? !z4 : z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        me2Var.a(z2, false);
                        ne2VarArr[i11] = ne2Var;
                        ne2 ne2Var2 = ((ne2[]) frameLayout.b)[i11];
                        if (i11 == 1) {
                            i5 = 10;
                        } else {
                            i5 = 0;
                        }
                        frameLayout.addView(ne2Var2, tzg.m(0.5f, -1, -1, i5, 0, 0));
                        ((ne2[]) frameLayout.b)[i11].setOnClickListener(new x6((byte) 3, frameLayout, z));
                        i11++;
                    } else {
                        ik7Var = frameLayout;
                        break;
                    }
                }
            case 10:
                ik7Var = new p48(21, 60, null, this.c, true);
                break;
            case 11:
                this.d = true;
                dsd dsdVar = new dsd(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = dsdVar;
                dsdVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new bp9(-1, an.M(148.0f)));
                ik7Var = view;
                break;
            case 12:
                final esd esdVar = new esd(context, null, (byte) 0);
                esdVar.setFocusable(false);
                esdVar.setItemAnimator(null);
                esdVar.setLayoutAnimation(null);
                esdVar.setPadding(an.M(11.0f), 0, an.M(11.0f), 0);
                esdVar.setClipToPadding(false);
                xh6 xh6Var = new xh6();
                xh6Var.i1(0);
                esdVar.setLayoutManager(xh6Var);
                final g0 g0Var = new g0(themeActivity, context);
                esdVar.setAdapter(g0Var);
                esdVar.setOnItemClickListener(new co9() {
                    @Override
                    public final void e(int i12, View view2) {
                        nrd B0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            B0 = ord.J;
                        } else {
                            B0 = ord.B0();
                        }
                        nrd nrdVar = B0;
                        g0 g0Var2 = g0Var;
                        if (i12 == g0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new jud(nrdVar, false, 1, false, z8));
                        } else {
                            mrd mrdVar = (mrd) g0Var2.e.get(i12);
                            int i13 = nrdVar.c0;
                            int i14 = mrdVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                ord.K1(nrdVar, z7, i14, view2);
                                b64.r(nrdVar, mrdVar.a);
                                ord.M1(themeActivity2);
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
                                themeActivity2.presentFragment(new jud(nrdVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = an.M(52.0f);
                        int i15 = left - M;
                        esd esdVar2 = esdVar;
                        if (i15 < 0) {
                            esdVar2.C0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > esdVar2.getMeasuredWidth()) {
                                esdVar2.C0(i16 - esdVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = esdVar2.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = esdVar2.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                esdVar.setOnItemLongClickListener((eo9) new m6a(this, g0Var, (byte) 16));
                esdVar.setLayoutParams(new bp9(-1, an.M(62.0f)));
                ik7Var = esdVar;
                break;
            case 13:
                ik7Var = new zrd(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                ik7Var = new hod(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ik7Var = new o0c(context, i6);
                break;
            case 16:
                yw5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View mk8Var = new mk8(context, yw5Var, 0);
                mk8Var.setImportantForAccessibility(4);
                ik7Var = mk8Var;
                break;
            case 17:
                View pi3Var = new pi3(context, themeActivity, themeActivity.f);
                pi3Var.setFocusable(false);
                pi3Var.setLayoutParams(new bp9(-1, -2));
                ik7Var = pi3Var;
                break;
            case 19:
                ik7Var = new wj9(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ?? oo9Var = new oo9(context, null);
                oo9Var.i3 = new ArrayList();
                oo9Var.k3 = i7;
                oo9Var.setPadding(0, an.M(12.0f), 0, an.M(12.0f));
                oo9Var.setFocusable(false);
                oo9Var.setItemAnimator(null);
                oo9Var.setLayoutAnimation(null);
                xh6 xh6Var2 = new xh6(0, false);
                oo9Var.j3 = xh6Var2;
                oo9Var.setLayoutManager(xh6Var2);
                oo9Var.setAdapter(new jt(oo9Var, (byte) 0));
                oo9Var.i(new kt(oo9Var, (byte) 0));
                oo9Var.setOnItemClickListener(new ht((Object) oo9Var, themeActivity, context, (byte) 0));
                oo9Var.I1();
                ik7Var = oo9Var;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ik7Var = new ck8(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                ik7 ik7Var2 = new ik7(context);
                ik7Var2.setDelegate(new m6a(this, ik7Var2, (byte) 15));
                ik7Var = ik7Var2;
                break;
            case 23:
                ?? xodVar = new xod(context);
                xodVar.H = -1;
                xodVar.I = 1.0f;
                ik7Var = xodVar;
                break;
        }
        return new pp9(ik7Var);
    }

    @Override
    public final void y(pp9 pp9Var) {
        boolean z;
        if (pp9Var.f == 4) {
            xud xudVar = (xud) pp9Var.a;
            if (pp9Var.b() == ord.o) {
                z = true;
            } else {
                z = false;
            }
            xudVar.setTypeChecked(z);
        }
    }
}
