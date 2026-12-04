package com.rodrigogz.campechemagico.data.repository

import com.rodrigogz.campechemagico.data.model.Cupon
import com.rodrigogz.campechemagico.data.model.TipoCupon

class CuponRepository {

    private val cupones = listOf(
        Cupon(
            id = 1,
            titulo = "Descuento en Casa de Artesanías",
            tituloEn = "Discount at Casa de Artesanías",
            descripcion = "20% de descuento en compras mayores a $500 MXN",
            descripcionEn = "20% off on purchases over $500 MXN",
            detalles = "Visita la Casa de Artesanías del Centro Histórico y obtén 20% de descuento en tu compra. Válido en hamacas, jipis, bordados y cerámica. No acumulable con otras promociones.",
            detallesEn = "Visit Casa de Artesanías in the Historic Center and get 20% off your purchase. Valid on hammocks, jipis, embroidery and ceramics. Not cumulative with other promotions.",
            icono = "shopping_bag",
            tipo = TipoCupon.ARTESANIA,
            descuento = "20%",
            validoHasta = "31 Ene 2026",
            codigo = "ARTE20CM"
        ),
        Cupon(
            id = 2,
            titulo = "2x1 en Restaurante La Pigua",
            tituloEn = "2x1 at La Pigua Restaurant",
            descripcion = "Paga 1 plato fuerte y llévate otro gratis",
            descripcionEn = "Pay for 1 main course and get another free",
            detalles = "Disfruta de la auténtica gastronomía campechana con esta promoción 2x1 en platos fuertes. Válido de lunes a viernes. Reservación requerida mencionando el cupón.",
            detallesEn = "Enjoy authentic Campeche cuisine with this 2x1 promotion on main courses. Valid Monday to Friday. Reservation required mentioning the coupon.",
            icono = "restaurant",
            tipo = TipoCupon.RESTAURANTE,
            descuento = "2x1",
            validoHasta = "15 Feb 2026",
            codigo = "PIGUA2X1"
        ),
        Cupon(
            id = 3,
            titulo = "Tour Gratis Centro Histórico",
            tituloEn = "Free Historic Center Tour",
            descripcion = "Recorrido guiado por el Centro Histórico UNESCO",
            descripcionEn = "Guided tour of the UNESCO Historic Center",
            detalles = "Tour de 2 horas por el Centro Histórico de Campeche, Patrimonio de la Humanidad. Incluye visita a la muralla, catedrales y museos. Salidas diarias a las 10:00 AM y 4:00 PM.",
            detallesEn = "2-hour tour of the Historic Center of Campeche, World Heritage Site. Includes visit to the wall, cathedrals and museums. Daily departures at 10:00 AM and 4:00 PM.",
            icono = "explore",
            tipo = TipoCupon.TOUR,
            descuento = "Gratis",
            validoHasta = "20 Dic 2025"
        ),
        Cupon(
            id = 4,
            titulo = "15% Descuento en Hotel Castelmar",
            tituloEn = "15% Discount at Hotel Castelmar",
            descripcion = "Hospédate en el corazón del Centro Histórico",
            descripcionEn = "Stay in the heart of the Historic Center",
            detalles = "Hotel boutique con vista a la muralla. 15% de descuento en estancias de 3 noches o más. Incluye desayuno buffet. Reserva directa con código CAMPECHE15.",
            detallesEn = "Boutique hotel overlooking the wall. 15% off on stays of 3 nights or more. Includes buffet breakfast. Direct booking with code CAMPECHE15.",
            icono = "hotel",
            tipo = TipoCupon.HOTEL,
            descuento = "15%",
            validoHasta = "31 Mar 2026",
            codigo = "CASTELMAR15"
        ),
        Cupon(
            id = 5,
            titulo = "Entrada con Descuento a Fuerte San Miguel",
            tituloEn = "Discounted Entry to Fuerte San Miguel",
            descripcion = "50% de descuento en entrada general",
            descripcionEn = "50% off general admission",
            detalles = "Visita el Museo Arqueológico de Campeche en el Fuerte de San Miguel. Admira la colección maya y las vistas panorámicas del Golfo. Válido presentando este cupón.",
            detallesEn = "Visit the Archaeological Museum of Campeche at Fuerte de San Miguel. Admire the Mayan collection and panoramic views of the Gulf. Valid by presenting this coupon.",
            icono = "account_balance",
            tipo = TipoCupon.MUSEO,
            descuento = "50%",
            validoHasta = "15 Ene 2026",
            codigo = "MUSEO50"
        ),
        Cupon(
            id = 6,
            titulo = "Promoción en Tienda de Hamacas",
            tituloEn = "Promotion at Hammock Store",
            descripcion = "Compra 2 hamacas y llévate la 3ra al 50%",
            descripcionEn = "Buy 2 hammocks and get the 3rd at 50% off",
            detalles = "Las mejores hamacas yucatecas hechas a mano. Variedad de colores y tamaños. Envíos a todo México. Visítanos en Calle 10 #25, Centro Histórico.",
            detallesEn = "The best handmade Yucatecan hammocks. Variety of colors and sizes. Shipping throughout Mexico. Visit us at Calle 10 #25, Historic Center.",
            icono = "weekend",
            tipo = TipoCupon.ARTESANIA,
            descuento = "50% 3ra",
            validoHasta = "28 Feb 2026"
        ),
        Cupon(
            id = 7,
            titulo = "Descuento en Tour a Calakmul",
            tituloEn = "Discount on Calakmul Tour",
            descripcion = "25% de descuento en tour completo",
            descripcionEn = "25% off complete tour",
            detalles = "Excursión de día completo a la zona arqueológica de Calakmul, en el corazón de la selva. Incluye transporte, guía certificado y lunch. Grupos pequeños.",
            detallesEn = "Full day excursion to Calakmul archaeological site in the heart of the jungle. Includes transportation, certified guide and lunch. Small groups.",
            icono = "hiking",
            tipo = TipoCupon.TOUR,
            descuento = "25%",
            validoHasta = "30 Abr 2026",
            codigo = "CALAKMUL25"
        ),
        Cupon(
            id = 8,
            titulo = "Oferta Especial en Museo del Barco",
            tituloEn = "Special Offer at Ship Museum",
            descripcion = "Entrada familiar por el precio de 2 adultos",
            descripcionEn = "Family admission for the price of 2 adults",
            detalles = "Museo interactivo sobre la historia naval y piratería en el Golfo de México. Incluye recorrido por réplica de galeón español. Perfecto para familias.",
            detallesEn = "Interactive museum about naval history and piracy in the Gulf of Mexico. Includes tour of Spanish galleon replica. Perfect for families.",
            icono = "directions_boat",
            tipo = TipoCupon.MUSEO,
            descuento = "Familiar",
            validoHasta = "20 Ene 2026"
        ),
        Cupon(
            id = 9,
            titulo = "Promoción en Café Colonial",
            tituloEn = "Promotion at Café Colonial",
            descripcion = "Café + Pan dulce por solo $50 MXN",
            descripcionEn = "Coffee + Sweet bread for only $50 MXN",
            detalles = "Empieza tu día con un delicioso café campechano y pan artesanal. Válido en desayunos de 7:00 AM a 11:00 AM. Ambiente colonial único.",
            detallesEn = "Start your day with delicious Campeche coffee and artisan bread. Valid for breakfast from 7:00 AM to 11:00 AM. Unique colonial atmosphere.",
            icono = "local_cafe",
            tipo = TipoCupon.RESTAURANTE,
            descuento = "$50",
            validoHasta = "15 Ene 2026",
            codigo = "CAFE50"
        ),
        Cupon(
            id = 10,
            titulo = "Descuento en Renta de Bicicletas",
            tituloEn = "Discount on Bicycle Rental",
            descripcion = "30% de descuento en renta de todo el día",
            descripcionEn = "30% off full day rental",
            detalles = "Recorre el malecón y el Centro Histórico en bicicleta. Incluye casco, candado y mapa turístico. Bicicletas en excelente estado. Renta de 9:00 AM a 7:00 PM.",
            detallesEn = "Tour the boardwalk and Historic Center by bike. Includes helmet, lock and tourist map. Bikes in excellent condition. Rental from 9:00 AM to 7:00 PM.",
            icono = "pedal_bike",
            tipo = TipoCupon.TRANSPORTE,
            descuento = "30%",
            validoHasta = "31 Dic 2025"
        ),
        Cupon(
            id = 11,
            titulo = "Tour Gastronómico con Descuento",
            tituloEn = "Gastronomic Tour with Discount",
            descripcion = "20% off en tour de comida callejera",
            descripcionEn = "20% off street food tour",
            detalles = "Descubre los sabores auténticos de Campeche. Visita 5 establecimientos locales probando antojitos, mariscos y postres tradicionales. Duración: 3 horas.",
            detallesEn = "Discover the authentic flavors of Campeche. Visit 5 local establishments trying snacks, seafood and traditional desserts. Duration: 3 hours.",
            icono = "restaurant_menu",
            tipo = TipoCupon.TOUR,
            descuento = "20%",
            validoHasta = "28 Feb 2026",
            codigo = "GASTRO20"
        ),
        Cupon(
            id = 12,
            titulo = "Promoción en Tienda de Jipis",
            tituloEn = "Promotion at Jipi Store",
            descripcion = "Compra jipi y recibe bolsa artesanal gratis",
            descripcionEn = "Buy jipi and get free artisan bag",
            detalles = "Auténticos jipis (sombreros de palma) tejidos a mano. Diversos estilos y colores. Regalo perfecto o recuerdo de Campeche. Calle 8, Centro.",
            detallesEn = "Authentic hand-woven Jipis (palm hats). Various styles and colors. Perfect gift or Campeche souvenir. Calle 8, Centro.",
            icono = "checkroom",
            tipo = TipoCupon.ARTESANIA,
            descuento = "Regalo",
            validoHasta = "20 Dic 2025"
        ),
        Cupon(
            id = 13,
            titulo = "Descuento en Transporte Turístico",
            tituloEn = "Discount on Tourist Transport",
            descripcion = "15% en pase del tranvía turístico",
            descripcionEn = "15% off tourist tram pass",
            detalles = "Recorrido narrado por los principales puntos del Centro Histórico. Subidas y bajadas ilimitadas durante todo el día. Salidas cada 30 minutos.",
            detallesEn = "Narrated tour of the main points of the Historic Center. Unlimited hop-on hop-off all day. Departures every 30 minutes.",
            icono = "tram",
            tipo = TipoCupon.TRANSPORTE,
            descuento = "15%",
            validoHasta = "31 Ene 2026"
        ),
        Cupon(
            id = 14,
            titulo = "Oferta en Fotografía Profesional",
            tituloEn = "Professional Photography Offer",
            descripcion = "Sesión de fotos + 10 digitales por $800 MXN",
            descripcionEn = "Photo session + 10 digital photos for $800 MXN",
            detalles = "Captura tus mejores momentos en Campeche con fotógrafo profesional. Sesión de 1 hora en locaciones del Centro Histórico. Entrega en 48 horas.",
            detallesEn = "Capture your best moments in Campeche with professional photographer. 1-hour session at Historic Center locations. Delivery in 48 hours.",
            icono = "photo_camera",
            tipo = TipoCupon.GENERAL,
            descuento = "$800",
            validoHasta = "15 Mar 2026"
        ),
        Cupon(
            id = 15,
            titulo = "Promoción Especial Fin de Semana",
            tituloEn = "Special Weekend Promotion",
            descripcion = "Paquete completo: Hotel + Tour + Comida",
            descripcionEn = "Complete package: Hotel + Tour + Food",
            detalles = "Experiencia completa de fin de semana: 2 noches de hotel, city tour, tour a Edzná y 3 comidas. Precio especial $2,500 por persona. Mínimo 2 personas.",
            detallesEn = "Complete weekend experience: 2 hotel nights, city tour, Edzna tour and 3 meals. Special price $2,500 per person. Minimum 2 people.",
            icono = "card_giftcard",
            tipo = TipoCupon.EVENTO,
            descuento = "Paquete",
            validoHasta = "30 Abr 2026",
            codigo = "WEEKEND2500"
        )
    )

    fun getAllCupones(): List<Cupon> = cupones

    fun getCuponById(id: Int): Cupon? = cupones.find { it.id == id }

    fun getRandomCupon(): Cupon = cupones.random()
}
