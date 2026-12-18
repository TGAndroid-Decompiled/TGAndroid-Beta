package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class z1e extends q3e {
    public final byte r;
    public final double s;
    public final tp9 t;

    public z1e(tp9 tp9Var, double d, byte b) {
        super(tp9Var, false);
        this.r = b;
        this.t = tp9Var;
        this.s = d;
    }

    @Override
    public final void n() {
        byte b = this.r;
        double d = this.s;
        tp9 tp9Var = this.t;
        switch (b) {
            case 0:
                ezd ezdVar = tp9Var.c;
                lzd o = o();
                ezdVar.getClass();
                if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                    JSONObject jSONObject = new JSONObject();
                    long l = ezdVar.l();
                    try {
                        jSONObject.put("requestId", l);
                        jSONObject.put("type", "SET_VOLUME");
                        jSONObject.put("mediaSessionId", ezdVar.p());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("level", d);
                        jSONObject.put("volume", jSONObject2);
                    } catch (JSONException unused) {
                    }
                    ezdVar.n(l, jSONObject.toString());
                    ezdVar.n.a(l, o);
                    return;
                }
                throw new IllegalArgumentException("Volume cannot be " + d);
            default:
                ezd ezdVar2 = tp9Var.c;
                lzd o2 = o();
                if (ezdVar2.f != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    long l2 = ezdVar2.l();
                    try {
                        jSONObject3.put("requestId", l2);
                        jSONObject3.put("type", "SET_PLAYBACK_RATE");
                        jSONObject3.put("playbackRate", d);
                        mif.i(ezdVar2.f, "mediaStatus should not be null");
                        jSONObject3.put("mediaSessionId", ezdVar2.f.b);
                    } catch (JSONException unused2) {
                    }
                    ezdVar2.n(l2, jSONObject3.toString());
                    ezdVar2.u.a(l2, o2);
                    return;
                }
                throw new Exception();
        }
    }
}
