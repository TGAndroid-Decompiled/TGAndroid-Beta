package org.telegram.utils.twidget;
public final class g implements o4d, n4d {
    public final Object a;

    public g(Object obj) {
        this.a = obj;
    }

    @Override
    public final void a(byte[] bArr) {
        WidgetEngineBackend.k((WidgetEngineBackend) this.a, bArr);
    }

    @Override
    public final void mo19run() {
        WidgetEngineBackend.m((o4d) this.a);
    }
}
