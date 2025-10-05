package com.example.laikipiatravel.data

import com.google.android.gms.maps.model.LatLng

data class Place(
    val name: String,
    val description: String,
    val imageUrl: String? = null,
    val location: LatLng? = null,
    val website: String? = null
)

data class Hotel(
    val name: String,
    val description: String,
    val priceHint: String? = null,
    val imageUrl: String? = null,
    val location: LatLng? = null,
    val phone: String? = null,
    val website: String? = null
)

object SeedData {
    val attractions: List<Place> = listOf(
        Place(
            name = "Ol Pejeta Conservancy",
            description = "Famed for rhino conservation, Big Five safaris, and the Sweetwaters Chimpanzee Sanctuary.",
            imageUrl = "https://images.unsplash.com/photo-1543244863-5f73efc95aa0",
            location = LatLng(0.0022, 36.9573),
            website = "https://www.olpejetaconservancy.org"
        ),
        Place(
            name = "Mount Kenya (Sirimon Gate)",
            description = "Northern approach to Mount Kenya National Park with alpine scenery and hiking.",
            imageUrl = "https://images.unsplash.com/photo-1558981403-c5f9899a28bc",
            location = LatLng(0.1576, 37.0466),
            website = "https://www.kws.go.ke/parks/mount-kenya-national-park-reserve"
        ),
        Place(
            name = "Ol Jogi Wildlife Conservancy",
            description = "Private conservancy with dramatic rock kopjes and diverse wildlife.",
            imageUrl = "https://images.unsplash.com/photo-1517420704952-d9f834cf9c34",
            location = LatLng(0.4700, 37.0670)
        ),
        Place(
            name = "Ngare Ndare Forest",
            description = "Blue pools, canopy walk and waterfalls at the foothills of Mt Kenya.",
            imageUrl = "https://images.unsplash.com/photo-1529070538774-1843cb3265df",
            location = LatLng(0.1767, 37.1139)
        ),
        Place(
            name = "Solio Game Reserve",
            description = "One of Kenya's most successful private rhino breeding reserves.",
            imageUrl = "https://images.unsplash.com/photo-1543244888-4e7d95b8aaf4",
            location = LatLng(-0.2100, 36.9800)
        )
    )

    val hotels: List<Hotel> = listOf(
        Hotel(
            name = "Fairmont Mount Kenya Safari Club",
            description = "Historic luxury hotel straddling the equator with stunning mountain views.",
            priceHint = "$$$$",
            imageUrl = "https://images.unsplash.com/photo-1501117716987-c8e00816b392",
            location = LatLng(0.0436, 37.0386),
            phone = "+254 20 2265555",
            website = "https://www.fairmont.com/mount-kenya/"
        ),
        Hotel(
            name = "Sweetwaters Serena Camp",
            description = "Tented camp inside Ol Pejeta with waterhole wildlife viewing.",
            priceHint = "$$$",
            imageUrl = "https://images.unsplash.com/photo-1528909514045-2fa4ac7a08ba",
            location = LatLng(0.0075, 36.9595),
            phone = "+254 709 998 000",
            website = "https://www.serenahotels.com/sweetwaters"
        ),
        Hotel(
            name = "Elewana Loisaba Tented Camp",
            description = "Clifftop luxury tents overlooking the Laikipia plateau.",
            priceHint = "$$$$",
            imageUrl = "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267",
            location = LatLng(0.6080, 36.8680),
            website = "https://www.elewanacollection.com/loisaba/loisaba-tented-camp"
        ),
        Hotel(
            name = "Alpine Retreat Nanyuki",
            description = "Cozy mid-range stay convenient to town and Mt Kenya.",
            priceHint = "$$",
            imageUrl = "https://images.unsplash.com/photo-1505692794403-34d4982f88aa",
            location = LatLng(0.0113, 37.0737)
        )
    )
}
