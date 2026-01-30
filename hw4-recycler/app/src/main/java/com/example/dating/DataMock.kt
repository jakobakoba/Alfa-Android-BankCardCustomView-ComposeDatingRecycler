package com.example.dating

object DataMock {
    fun getUsers(): List<User> = listOf(
        User("Анна", 28, "Люблю путешествия и фотографию", R.drawable.girl1),
        User("Максим", 32, "Занимаюсь спортом и программированием", R.drawable.guy1),
        User("София", 25, "Ищу серьезные отношения", R.drawable.girl2),
        User("Артем", 30, "Люблю активный отдых и кино", R.drawable.guy2),
        User("Виктория", 27, "Обожаю животных и кулинарию", R.drawable.girl3),
        User("Дмитрий", 35, "Предприниматель, ищу спутницу жизни", R.drawable.guy3),
        User("Екатерина", 29, "Фотограф, мечтаю о семье", R.drawable.girl4),
        User("Иван", 31, "Работаю в IT, увлекаюсь музыкой", R.drawable.guy4)
    )
}