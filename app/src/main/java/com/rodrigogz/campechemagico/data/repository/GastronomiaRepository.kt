package com.rodrigogz.campechemagico.data.repository

import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.data.model.CategoriaGastronomica
import com.rodrigogz.campechemagico.data.model.PlatoTipico
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class GastronomiaRepository {
    private val platosTipicos = listOf(
        PlatoTipico(
            id = 1,
            nombre = "Pan de Cazón",
            nombreEn = "Dogfish Bread",
            descripcion = "Emblemático platillo campechano que consiste en tortillas de maíz rellenas con cazón desmenuzado, frijol negro y bañadas en salsa de jitomate. Se sirve en capas como un pastel.",
            descripcionEn = "Emblematic Campeche dish consisting of corn tortillas filled with shredded dogfish, black beans and bathed in tomato sauce. Served in layers like a cake.",
            imagenRes = R.drawable.platillo_pan_cazon,
            ingredientesPrincipales = listOf("Cazón", "Tortillas de maíz", "Frijol negro", "Jitomate", "Habanero"),
            ingredientesPrincipalesEn = listOf("Dogfish", "Corn tortillas", "Black beans", "Tomato", "Habanero"),
            categoria = CategoriaGastronomica.PLATO_FUERTE,
            restaurantesRecomendados = listOf(1, 2, 3)
        ),
        PlatoTipico(
            id = 2,
            nombre = "Pámpano en Escabeche",
            nombreEn = "Pickled Pompano",
            descripcion = "Pescado pámpano frito marinado en una salsa agridulce con cebolla morada, zanahoria, pimientos y especias. Un clásico de la cocina campechana con influencia española.",
            descripcionEn = "Fried pompano fish marinated in a sweet and sour sauce with purple onion, carrot, peppers and spices. A classic of Campeche cuisine with Spanish influence.",
            imagenRes = R.drawable.platillo_pampano_escabeche,
            ingredientesPrincipales = listOf("Pámpano", "Cebolla morada", "Vinagre", "Orégano", "Laurel"),
            ingredientesPrincipalesEn = listOf("Pompano", "Purple onion", "Vinegar", "Oregano", "Bay leaf"),
            categoria = CategoriaGastronomica.PLATO_FUERTE,
            restaurantesRecomendados = listOf(1, 4)
        ),
        PlatoTipico(
            id = 3,
            nombre = "Camarones al Coco",
            nombreEn = "Coconut Shrimp",
            descripcion = "Camarones empanizados con coco rallado, fritos hasta quedar dorados y crujientes. Se sirven con una deliciosa salsa agridulce de piña o mango.",
            descripcionEn = "Shrimp breaded with shredded coconut, fried until golden and crispy. Served with a delicious sweet and sour pineapple or mango sauce.",
            imagenRes = R.drawable.platillo_camarones_coco,
            ingredientesPrincipales = listOf("Camarones", "Coco rallado", "Piña", "Mango", "Pan molido"),
            ingredientesPrincipalesEn = listOf("Shrimp", "Shredded coconut", "Pineapple", "Mango", "Breadcrumbs"),
            categoria = CategoriaGastronomica.PLATO_FUERTE,
            restaurantesRecomendados = listOf(2, 3, 5)
        ),
        PlatoTipico(
            id = 4,
            nombre = "Chocolomo",
            nombreEn = "Chocolomo",
            descripcion = "Caldo tradicional preparado con vísceras de res (hígado, corazón, riñones) cocidas con especias. Se sirve caliente acompañado de cilantro, limón y chile habanero. Ideal para el desayuno.",
            descripcionEn = "Traditional broth prepared with beef offal (liver, heart, kidneys) cooked with spices. Served hot accompanied by cilantro, lime and habanero chile. Ideal for breakfast.",
            imagenRes = R.drawable.platillo_chocolomo,
            ingredientesPrincipales = listOf("Vísceras de res", "Especias", "Cilantro", "Limón", "Chile habanero"),
            ingredientesPrincipalesEn = listOf("Beef offal", "Spices", "Cilantro", "Lime", "Habanero chile"),
            categoria = CategoriaGastronomica.PLATO_FUERTE,
            restaurantesRecomendados = listOf(6, 7)
        ),
        PlatoTipico(
            id = 5,
            nombre = "Dulce de Calabaza",
            nombreEn = "Candied Pumpkin",
            descripcion = "Calabaza cocida lentamente en almíbar de piloncillo con canela y clavo. Postre tradicional de textura suave y sabor dulce intenso. Se sirve frío.",
            descripcionEn = "Pumpkin slowly cooked in piloncillo syrup with cinnamon and clove. Traditional dessert with soft texture and intense sweet flavor. Served cold.",
            imagenRes = R.drawable.platillo_dulce_calabaza,
            ingredientesPrincipales = listOf("Calabaza", "Piloncillo", "Canela", "Clavo", "Agua"),
            ingredientesPrincipalesEn = listOf("Pumpkin", "Piloncillo", "Cinnamon", "Clove", "Water"),
            categoria = CategoriaGastronomica.POSTRE,
            restaurantesRecomendados = listOf(8, 9)
        ),
        PlatoTipico(
            id = 6,
            nombre = "Dulce de Papaya",
            nombreEn = "Candied Papaya",
            descripcion = "Papaya verde cocida en almíbar con piloncillo y especias aromáticas. Dulce regional de consistencia firme y brillante. Perfecto para acompañar con queso crema.",
            descripcionEn = "Green papaya cooked in syrup with piloncillo and aromatic spices. Regional candy with firm and shiny consistency. Perfect to accompany with cream cheese.",
            imagenRes = R.drawable.platillo_dulce_papaya,
            ingredientesPrincipales = listOf("Papaya verde", "Piloncillo", "Canela", "Cal", "Agua"),
            ingredientesPrincipalesEn = listOf("Green papaya", "Piloncillo", "Cinnamon", "Lime", "Water"),
            categoria = CategoriaGastronomica.POSTRE,
            restaurantesRecomendados = listOf(8, 9)
        ),
        PlatoTipico(
            id = 7,
            nombre = "Cocoyol",
            nombreEn = "Cocoyol Candy",
            descripcion = "Dulce elaborado con la pulpa del coco de la palma cocoyol, cocido con azúcar morena hasta formar una pasta oscura y aromática. Tradicional de la región.",
            descripcionEn = "Sweet made with the pulp of the cocoyol palm coconut, cooked with brown sugar until forming a dark and aromatic paste. Traditional of the region.",
            imagenRes = R.drawable.platillo_cocoyol,
            ingredientesPrincipales = listOf("Cocoyol", "Azúcar morena", "Canela"),
            ingredientesPrincipalesEn = listOf("Cocoyol", "Brown sugar", "Cinnamon"),
            categoria = CategoriaGastronomica.POSTRE,
            restaurantesRecomendados = listOf(8)
        ),
        PlatoTipico(
            id = 8,
            nombre = "Panuchos",
            nombreEn = "Panuchos",
            descripcion = "Tortillas fritas rellenas de frijol negro refritos, cubiertas con pollo o pavo deshebrado, lechuga, tomate, cebolla encurtida y aguacate.",
            descripcionEn = "Fried tortillas filled with refried black beans, topped with shredded chicken or turkey, lettuce, tomato, pickled onion and avocado.",
            imagenRes = R.drawable.platillo_panuchos,
            ingredientesPrincipales = listOf("Tortillas", "Frijol negro", "Pollo", "Cebolla morada", "Aguacate"),
            ingredientesPrincipalesEn = listOf("Tortillas", "Black beans", "Chicken", "Purple onion", "Avocado"),
            categoria = CategoriaGastronomica.ANTOJITO,
            restaurantesRecomendados = listOf(6, 7, 10)
        )
    )

    fun getPlatosTipicos(): Flow<List<PlatoTipico>> = flowOf(platosTipicos)

    fun getPlatoById(id: Int): PlatoTipico? = platosTipicos.find { it.id == id }

    fun getPlatosByCategoria(categoria: CategoriaGastronomica): Flow<List<PlatoTipico>> =
        flowOf(platosTipicos.filter { it.categoria == categoria })
}
